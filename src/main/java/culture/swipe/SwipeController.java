package culture.swipe;

import culture.place.PlaceRepository;
import culture.route.RouteCache;
import culture.web.Devices;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.Collections;
import java.util.Map;

@RestController
public class SwipeController {
    private final SwipeRepository swipes;
    private final PlaceRepository places;
    private final SeenStore seen;
    private final RouteCache routes;

    public SwipeController(SwipeRepository swipes, PlaceRepository places, SeenStore seen, RouteCache routes) {
        this.swipes = swipes;
        this.places = places;
        this.seen = seen;
        this.routes = routes;
    }

    @PostMapping("/api/swipes")
    public Map<String, Object> swipe(@RequestHeader("X-Device-Id") String deviceId, @RequestBody SwipeRequest req) {
        Devices.check(deviceId);
        if (!places.findById(req.getPlaceId()).isPresent()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "place not found");
        }
        swipes.save(deviceId, req.getPlaceId(), req.isLiked());
        seen.add(deviceId, req.getPlaceId());
        routes.clear(deviceId);
        return Collections.singletonMap("saved", true);
    }
}

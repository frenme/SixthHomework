package culture.swipe;

import culture.route.RouteCache;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collections;
import java.util.Map;

@RestController
public class SwipeController {
    private final SwipeRepository swipes;
    private final SeenStore seen;
    private final RouteCache routes;

    public SwipeController(SwipeRepository swipes, SeenStore seen, RouteCache routes) {
        this.swipes = swipes;
        this.seen = seen;
        this.routes = routes;
    }

    @PostMapping("/api/swipes")
    public Map<String, Object> swipe(@RequestHeader("X-Device-Id") String deviceId, @RequestBody SwipeRequest req) {
        swipes.save(deviceId, req.getPlaceId(), req.isLiked());
        seen.add(deviceId, req.getPlaceId());
        routes.clear(deviceId);
        return Collections.singletonMap("saved", true);
    }
}

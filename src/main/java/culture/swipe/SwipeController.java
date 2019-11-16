package culture.swipe;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collections;
import java.util.Map;

@RestController
public class SwipeController {
    private final SwipeRepository swipes;

    public SwipeController(SwipeRepository swipes) {
        this.swipes = swipes;
    }

    @PostMapping("/api/swipes")
    public Map<String, Object> swipe(@RequestHeader("X-Device-Id") String deviceId, @RequestBody SwipeRequest req) {
        swipes.save(deviceId, req.getPlaceId(), req.isLiked());
        return Collections.singletonMap("saved", true);
    }
}

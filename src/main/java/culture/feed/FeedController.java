package culture.feed;

import culture.place.Place;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class FeedController {
    private final FeedService feed;

    public FeedController(FeedService feed) {
        this.feed = feed;
    }

    @GetMapping("/api/feed")
    public List<Place> feed(@RequestHeader("X-Device-Id") String deviceId,
                            @RequestParam String city,
                            @RequestParam(defaultValue = "10") int limit) {
        return feed.next(deviceId, city, limit);
    }
}

package culture.feed;

import culture.place.Place;
import culture.place.PlaceRepository;
import culture.swipe.SeenStore;
import culture.swipe.SwipeRepository;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class FeedService {
    private final PlaceRepository places;
    private final SwipeRepository swipes;
    private final SeenStore seenStore;

    public FeedService(PlaceRepository places, SwipeRepository swipes, SeenStore seenStore) {
        this.places = places;
        this.swipes = swipes;
        this.seenStore = seenStore;
    }

    public List<Place> next(String deviceId, String city, int limit) {
        Set<Integer> seen = seenIds(deviceId);
        TasteProfile taste = TasteProfile.of(places.findByIds(swipes.likedIds(deviceId)));
        return places.findByCity(city).stream()
                .filter(p -> !seen.contains(p.getId()))
                .sorted(Comparator.comparingDouble(taste::score).reversed())
                .limit(limit)
                .collect(Collectors.toList());
    }

    private Set<Integer> seenIds(String deviceId) {
        Set<Integer> ids = seenStore.ids(deviceId);
        if (ids.isEmpty()) {
            List<Integer> fromDb = swipes.swipedIds(deviceId);
            if (!fromDb.isEmpty()) {
                seenStore.addAll(deviceId, fromDb);
                return new HashSet<>(fromDb);
            }
        }
        return ids;
    }
}

package culture.route;

import culture.place.Place;
import culture.place.PlaceRepository;
import culture.swipe.SwipeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class RouteService {
    private final PlaceRepository places;
    private final SwipeRepository swipes;

    public RouteService(PlaceRepository places, SwipeRepository swipes) {
        this.places = places;
        this.swipes = swipes;
    }

    public RouteResponse build(String deviceId, String city, int hours, Double lat, Double lon) {
        return RoutePlanner.plan(likedInCity(deviceId, city), hours * 60, lat, lon);
    }

    private List<Place> likedInCity(String deviceId, String city) {
        return places.findByIds(swipes.likedIds(deviceId)).stream()
                .filter(p -> p.getCity().equalsIgnoreCase(city))
                .collect(Collectors.toList());
    }
}

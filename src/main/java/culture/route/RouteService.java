package culture.route;

import culture.place.Place;
import culture.place.PlaceRepository;
import culture.swipe.SwipeRepository;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class RouteService {
    private final PlaceRepository places;
    private final SwipeRepository swipes;
    private final RouteCache cache;
    private final ObjectMapper mapper;

    public RouteService(PlaceRepository places, SwipeRepository swipes, RouteCache cache, ObjectMapper mapper) {
        this.places = places;
        this.swipes = swipes;
        this.cache = cache;
        this.mapper = mapper;
    }

    public RouteResponse build(String deviceId, String city, int hours, Double lat, Double lon) {
        List<Place> liked = likedInCity(deviceId, city);
        RouteResponse route = RoutePlanner.plan(liked, hours * 60, lat, lon);
        Set<Integer> seen = new HashSet<>(swipes.swipedIds(deviceId));
        List<Place> candidates = places.findByCity(city).stream()
                .filter(p -> !seen.contains(p.getId()))
                .collect(Collectors.toList());
        return route.withSuggestions(Suggester.suggest(liked, candidates, 3));
    }

    public String buildJson(String deviceId, String city, int hours, Double lat, Double lon) {
        String key = "route:" + deviceId + ":" + city.toLowerCase() + ":" + hours + ":" + lat + ":" + lon;
        String cached = cache.get(key);
        if (cached != null) {
            return cached;
        }
        try {
            String json = mapper.writeValueAsString(build(deviceId, city, hours, lat, lon));
            cache.put(deviceId, key, json);
            return json;
        } catch (JsonProcessingException e) {
            throw new IllegalStateException(e);
        }
    }

    private List<Place> likedInCity(String deviceId, String city) {
        return places.findByIds(swipes.likedIds(deviceId)).stream()
                .filter(p -> p.getCity().equalsIgnoreCase(city))
                .collect(Collectors.toList());
    }
}

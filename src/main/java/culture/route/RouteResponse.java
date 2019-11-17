package culture.route;

import culture.place.Place;

import java.util.List;

public class RouteResponse {
    private final List<Stop> stops;
    private final int totalMinutes;
    private final int walkMinutes;
    private final List<Place> skipped;
    private final List<Suggestion> suggestions;

    public RouteResponse(List<Stop> stops, int totalMinutes, int walkMinutes, List<Place> skipped,
                         List<Suggestion> suggestions) {
        this.stops = stops;
        this.totalMinutes = totalMinutes;
        this.walkMinutes = walkMinutes;
        this.skipped = skipped;
        this.suggestions = suggestions;
    }

    public RouteResponse withSuggestions(List<Suggestion> list) {
        return new RouteResponse(stops, totalMinutes, walkMinutes, skipped, list);
    }

    public List<Stop> getStops() {
        return stops;
    }

    public int getTotalMinutes() {
        return totalMinutes;
    }

    public int getWalkMinutes() {
        return walkMinutes;
    }

    public List<Place> getSkipped() {
        return skipped;
    }

    public List<Suggestion> getSuggestions() {
        return suggestions;
    }
}

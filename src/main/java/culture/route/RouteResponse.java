package culture.route;

import culture.place.Place;

import java.util.List;

public class RouteResponse {
    private final List<Stop> stops;
    private final int totalMinutes;
    private final int walkMinutes;
    private final List<Place> skipped;

    public RouteResponse(List<Stop> stops, int totalMinutes, int walkMinutes, List<Place> skipped) {
        this.stops = stops;
        this.totalMinutes = totalMinutes;
        this.walkMinutes = walkMinutes;
        this.skipped = skipped;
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
}

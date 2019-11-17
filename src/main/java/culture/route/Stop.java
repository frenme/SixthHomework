package culture.route;

import culture.place.Place;

public class Stop {
    private final Place place;
    private final int walkMinutes;
    private final int startMinute;

    public Stop(Place place, int walkMinutes, int startMinute) {
        this.place = place;
        this.walkMinutes = walkMinutes;
        this.startMinute = startMinute;
    }

    public Place getPlace() {
        return place;
    }

    public int getWalkMinutes() {
        return walkMinutes;
    }

    public int getStartMinute() {
        return startMinute;
    }
}

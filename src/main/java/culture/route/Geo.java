package culture.route;

import culture.place.Place;

public final class Geo {
    private static final double EARTH_RADIUS = 6371000.0;
    private static final double WALK_METERS_PER_MINUTE = 80.0;

    private Geo() {
    }

    public static double meters(double lat1, double lon1, double lat2, double lon2) {
        double p1 = Math.toRadians(lat1);
        double p2 = Math.toRadians(lat2);
        double dp = p2 - p1;
        double dl = Math.toRadians(lon2 - lon1);
        double a = Math.sin(dp / 2) * Math.sin(dp / 2)
                + Math.cos(p1) * Math.cos(p2) * Math.sin(dl / 2) * Math.sin(dl / 2);
        return 2 * EARTH_RADIUS * Math.asin(Math.sqrt(a));
    }

    public static double meters(Place a, Place b) {
        return meters(a.getLat(), a.getLon(), b.getLat(), b.getLon());
    }

    public static int walkMinutes(double meters) {
        return (int) Math.ceil(meters / WALK_METERS_PER_MINUTE);
    }
}

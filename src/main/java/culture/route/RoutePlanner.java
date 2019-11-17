package culture.route;

import culture.place.Place;

import java.util.ArrayList;
import java.util.List;

public final class RoutePlanner {
    private RoutePlanner() {
    }

    public static Place pickStart(List<Place> places, Double lat, Double lon) {
        Place best = places.get(0);
        if (lat != null && lon != null) {
            double bestDist = Geo.meters(lat, lon, best.getLat(), best.getLon());
            for (Place p : places) {
                double d = Geo.meters(lat, lon, p.getLat(), p.getLon());
                if (d < bestDist) {
                    best = p;
                    bestDist = d;
                }
            }
            return best;
        }
        double cLat = 0;
        double cLon = 0;
        for (Place p : places) {
            cLat += p.getLat();
            cLon += p.getLon();
        }
        cLat /= places.size();
        cLon /= places.size();
        double bestDist = Geo.meters(cLat, cLon, best.getLat(), best.getLon());
        for (Place p : places) {
            double d = Geo.meters(cLat, cLon, p.getLat(), p.getLon());
            if (d > bestDist) {
                best = p;
                bestDist = d;
            }
        }
        return best;
    }

    public static List<Place> order(List<Place> places, Place start) {
        List<Place> left = new ArrayList<>(places);
        List<Place> out = new ArrayList<>();
        left.remove(start);
        out.add(start);
        Place cur = start;
        while (!left.isEmpty()) {
            Place best = left.get(0);
            double bestDist = Geo.meters(cur, best);
            for (Place p : left) {
                double d = Geo.meters(cur, p);
                if (d < bestDist) {
                    best = p;
                    bestDist = d;
                }
            }
            left.remove(best);
            out.add(best);
            cur = best;
        }
        return out;
    }

    public static RouteResponse plan(List<Place> places, int minutes, Double lat, Double lon) {
        List<Stop> stops = new ArrayList<>();
        List<Place> skipped = new ArrayList<>();
        if (places.isEmpty()) {
            return new RouteResponse(stops, 0, 0, skipped, new ArrayList<>());
        }
        int used = 0;
        int walkTotal = 0;
        Place prev = null;
        for (Place p : order(places, pickStart(places, lat, lon))) {
            int walk = prev == null ? 0 : Geo.walkMinutes(Geo.meters(prev, p));
            int need = walk + p.getVisitMinutes();
            if (!stops.isEmpty() && used + need > minutes) {
                skipped.add(p);
                continue;
            }
            stops.add(new Stop(p, walk, used + walk));
            used += need;
            walkTotal += walk;
            prev = p;
        }
        return new RouteResponse(stops, used, walkTotal, skipped, new ArrayList<>());
    }
}

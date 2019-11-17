package culture.route;

import culture.place.Place;

import java.util.ArrayList;
import java.util.List;

public final class RoutePlanner {
    private RoutePlanner() {
    }

    public static List<Place> order(List<Place> places) {
        List<Place> left = new ArrayList<>(places);
        List<Place> out = new ArrayList<>();
        if (left.isEmpty()) {
            return out;
        }
        Place cur = left.remove(0);
        out.add(cur);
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

    public static RouteResponse plan(List<Place> places, int minutes) {
        List<Stop> stops = new ArrayList<>();
        List<Place> skipped = new ArrayList<>();
        int used = 0;
        int walkTotal = 0;
        Place prev = null;
        for (Place p : order(places)) {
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
        return new RouteResponse(stops, used, walkTotal, skipped);
    }
}

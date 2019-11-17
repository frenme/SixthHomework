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
}

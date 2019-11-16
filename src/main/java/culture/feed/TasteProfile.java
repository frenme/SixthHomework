package culture.feed;

import culture.place.Place;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TasteProfile {
    private final Map<String, Double> weights;
    private final int count;

    private TasteProfile(Map<String, Double> weights, int count) {
        this.weights = weights;
        this.count = count;
    }

    public static TasteProfile of(List<Place> liked) {
        Map<String, Double> w = new HashMap<>();
        for (Place p : liked) {
            for (Map.Entry<String, Double> e : vector(p).entrySet()) {
                w.merge(e.getKey(), e.getValue(), Double::sum);
            }
        }
        return new TasteProfile(w, liked.size());
    }

    public static Map<String, Double> vector(Place p) {
        Map<String, Double> v = new HashMap<>();
        v.put("c:" + p.getCategory(), 2.0);
        for (String t : p.getTags()) {
            v.put("t:" + t, 1.0);
        }
        return v;
    }

    public double score(Place p) {
        double base = p.getPopularity() / 100.0;
        if (count == 0) {
            return base;
        }
        double s = 0;
        for (String key : vector(p).keySet()) {
            s += weights.getOrDefault(key, 0.0);
        }
        return s / count + base;
    }
}

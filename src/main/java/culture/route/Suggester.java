package culture.route;

import culture.feed.TasteProfile;
import culture.place.Place;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class Suggester {
    private Suggester() {
    }

    public static List<Suggestion> suggest(List<Place> liked, List<Place> candidates, int limit) {
        List<Suggestion> out = new ArrayList<>();
        if (liked.isEmpty()) {
            return out;
        }
        Map<String, Double> profile = new HashMap<>();
        double lat = 0;
        double lon = 0;
        for (Place p : liked) {
            for (Map.Entry<String, Double> e : TasteProfile.vector(p).entrySet()) {
                profile.merge(e.getKey(), e.getValue(), Double::sum);
            }
            lat += p.getLat();
            lon += p.getLon();
        }
        lat /= liked.size();
        lon /= liked.size();
        for (Place c : candidates) {
            Map<String, Double> v = TasteProfile.vector(c);
            double taste = cosine(profile, v);
            double km = Geo.meters(lat, lon, c.getLat(), c.getLon()) / 1000.0;
            double score = 0.7 * taste + 0.3 / (1.0 + km);
            out.add(new Suggestion(c, Math.round(score * 100) / 100.0, mostSimilar(liked, v).getTitle()));
        }
        out.sort((a, b) -> Double.compare(b.getScore(), a.getScore()));
        return out.size() > limit ? new ArrayList<>(out.subList(0, limit)) : out;
    }

    private static Place mostSimilar(List<Place> liked, Map<String, Double> v) {
        Place best = liked.get(0);
        double bestSim = -1;
        for (Place p : liked) {
            double sim = cosine(TasteProfile.vector(p), v);
            if (sim > bestSim) {
                best = p;
                bestSim = sim;
            }
        }
        return best;
    }

    private static double cosine(Map<String, Double> a, Map<String, Double> b) {
        double dot = 0;
        for (Map.Entry<String, Double> e : a.entrySet()) {
            Double other = b.get(e.getKey());
            if (other != null) {
                dot += e.getValue() * other;
            }
        }
        double na = norm(a);
        double nb = norm(b);
        return na == 0 || nb == 0 ? 0 : dot / (na * nb);
    }

    private static double norm(Map<String, Double> v) {
        double s = 0;
        for (double x : v.values()) {
            s += x * x;
        }
        return Math.sqrt(s);
    }
}

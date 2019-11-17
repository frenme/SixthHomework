package culture.route;

import culture.place.Place;

public class Suggestion {
    private final Place place;
    private final double score;
    private final String because;

    public Suggestion(Place place, double score, String because) {
        this.place = place;
        this.score = score;
        this.because = because;
    }

    public Place getPlace() {
        return place;
    }

    public double getScore() {
        return score;
    }

    public String getBecause() {
        return because;
    }
}

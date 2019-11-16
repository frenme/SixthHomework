package culture.place;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/places")
public class PlacesController {
    private final PlaceRepository places;

    public PlacesController(PlaceRepository places) {
        this.places = places;
    }

    @GetMapping
    public List<Place> list(@RequestParam(required = false) String city) {
        return city == null ? places.findAll() : places.findByCity(city);
    }

    @GetMapping("/{id}")
    public Place one(@PathVariable int id) {
        return places.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "place not found"));
    }
}

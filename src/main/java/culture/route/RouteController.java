package culture.route;

import culture.web.Devices;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RouteController {
    private final RouteService routes;

    public RouteController(RouteService routes) {
        this.routes = routes;
    }

    @GetMapping("/api/route")
    public ResponseEntity<String> route(@RequestHeader("X-Device-Id") String deviceId,
                                        @RequestParam String city,
                                        @RequestParam(defaultValue = "4") int hours,
                                        @RequestParam(required = false) Double lat,
                                        @RequestParam(required = false) Double lon) {
        Devices.check(deviceId);
        String json = routes.buildJson(deviceId, city, Math.max(1, Math.min(hours, 24)), lat, lon);
        return ResponseEntity.ok().contentType(MediaType.APPLICATION_JSON).body(json);
    }
}

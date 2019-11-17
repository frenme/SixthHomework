package culture.route;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

import java.util.Set;
import java.util.concurrent.TimeUnit;

@Component
public class RouteCache {
    private final StringRedisTemplate redis;

    public RouteCache(StringRedisTemplate redis) {
        this.redis = redis;
    }

    public String get(String key) {
        return redis.opsForValue().get(key);
    }

    public void put(String deviceId, String key, String json) {
        redis.opsForValue().set(key, json, 10, TimeUnit.MINUTES);
        String setKey = setKey(deviceId);
        redis.opsForSet().add(setKey, key);
        redis.expire(setKey, 1, TimeUnit.HOURS);
    }

    public void clear(String deviceId) {
        String setKey = setKey(deviceId);
        Set<String> keys = redis.opsForSet().members(setKey);
        if (keys != null && !keys.isEmpty()) {
            redis.delete(keys);
        }
        redis.delete(setKey);
    }

    private String setKey(String deviceId) {
        return "routekeys:" + deviceId;
    }
}

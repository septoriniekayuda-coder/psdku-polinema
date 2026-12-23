package ac.id.polinema.organisasi_backend.config;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.stereotype.Component;

@Component
public class TokenStore {

    public static final long TTL_MS = 8L * 60 * 60 * 1000;

    private record Entry(String username, long expiresAt) {}

    private final Map<String, Entry> tokens = new ConcurrentHashMap<>();

    public String issue(String username) {
        String token = UUID.randomUUID().toString();
        tokens.put(token, new Entry(username, System.currentTimeMillis() + TTL_MS));
        return token;
    }

    public Optional<String> resolve(String token) {
        Entry e = tokens.get(token);
        if (e == null) return Optional.empty();
        if (System.currentTimeMillis() > e.expiresAt()) {
            tokens.remove(token);
            return Optional.empty();
        }
        return Optional.of(e.username());
    }

    public void revoke(String token) {
        tokens.remove(token);
    }
}

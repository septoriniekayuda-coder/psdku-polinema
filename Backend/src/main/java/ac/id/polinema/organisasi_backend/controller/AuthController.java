package ac.id.polinema.organisasi_backend.controller;

import ac.id.polinema.organisasi_backend.config.TokenStore;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    public record LoginRequest(String email, String password) {}

    private final UserDetailsService userDetailsService;
    private final PasswordEncoder passwordEncoder;
    private final TokenStore tokenStore;

    public AuthController(UserDetailsService userDetailsService, PasswordEncoder passwordEncoder, TokenStore tokenStore) {
        this.userDetailsService = userDetailsService;
        this.passwordEncoder = passwordEncoder;
        this.tokenStore = tokenStore;
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> login(@RequestBody LoginRequest req) {
        if (req == null || req.email() == null || req.password() == null) {
            return ResponseEntity.badRequest().body(Map.of("message", "Email dan password wajib diisi"));
        }
        UserDetails user;
        try {
            user = userDetailsService.loadUserByUsername(req.email());
        } catch (UsernameNotFoundException e) {
            return unauthorized();
        }
        if (!passwordEncoder.matches(req.password(), user.getPassword())) {
            return unauthorized();
        }
        String token = tokenStore.issue(user.getUsername());
        return ResponseEntity.ok(Map.of(
                "accessToken", token,
                "expiresIn", TokenStore.TTL_MS,
                "email", user.getUsername(),
                "nama", "Administrator",
                "role", "super_admin"));
    }

    @PostMapping("/logout")
    public ResponseEntity<Void> logout(@RequestHeader(value = "Authorization", required = false) String auth) {
        if (auth != null && auth.startsWith("Bearer ")) {
            tokenStore.revoke(auth.substring(7).trim());
        }
        return ResponseEntity.noContent().build();
    }

    private ResponseEntity<Map<String, Object>> unauthorized() {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("message", "Email atau password salah"));
    }
}

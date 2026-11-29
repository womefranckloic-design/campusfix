package cm.campusfix.api;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(originPatterns = {"http://localhost:[*]", "http://127.0.0.1:[*]"})
public class AdminAuthController {
    private static final String ADMIN_SESSION_KEY = "CAMPUSFIX_ADMIN";
    private final String adminPassword;

    public AdminAuthController(@Value("${campusfix.admin.password:}") String adminPassword) {
        this.adminPassword = adminPassword;
    }

    public record LoginRequest(String password) {}

    @PostMapping("/login")
    public Map<String, Boolean> login(@RequestBody LoginRequest request, HttpServletRequest servletRequest) {
        if (adminPassword.isBlank()) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE, "Le mot de passe administrateur n’est pas configuré.");
        }
        String supplied = request == null || request.password() == null ? "" : request.password();
        boolean matches = MessageDigest.isEqual(adminPassword.getBytes(StandardCharsets.UTF_8), supplied.getBytes(StandardCharsets.UTF_8));
        if (!matches) throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Mot de passe incorrect.");
        HttpSession session = servletRequest.getSession(true);
        servletRequest.changeSessionId();
        session.setAttribute(ADMIN_SESSION_KEY, Boolean.TRUE);
        return Map.of("authenticated", true);
    }

    @GetMapping("/me")
    public Map<String, Boolean> current(HttpSession session) {
        return Map.of("authenticated", Boolean.TRUE.equals(session.getAttribute(ADMIN_SESSION_KEY)));
    }

    @PostMapping("/logout")
    public Map<String, Boolean> logout(HttpSession session) {
        session.invalidate();
        return Map.of("authenticated", false);
    }
}

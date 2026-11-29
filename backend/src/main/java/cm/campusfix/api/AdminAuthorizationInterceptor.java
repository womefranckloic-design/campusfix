package cm.campusfix.api;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class AdminAuthorizationInterceptor implements HandlerInterceptor {
    private static final String ADMIN_SESSION_KEY = "CAMPUSFIX_ADMIN";

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String path = request.getRequestURI().substring(request.getContextPath().length());
        boolean publicCreate = "POST".equals(request.getMethod()) && "/api/incidents".equals(path);
        boolean publicTracking = "GET".equals(request.getMethod()) && path.matches("/api/incidents/track/[a-fA-F0-9-]{36}");
        if (publicCreate || publicTracking) return true;

        HttpSession session = request.getSession(false);
        if (session != null && Boolean.TRUE.equals(session.getAttribute(ADMIN_SESSION_KEY))) return true;

        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        response.setContentType("application/json;charset=UTF-8");
        response.getWriter().write("{\"error\":\"Connexion administrateur requise.\"}");
        return false;
    }
}

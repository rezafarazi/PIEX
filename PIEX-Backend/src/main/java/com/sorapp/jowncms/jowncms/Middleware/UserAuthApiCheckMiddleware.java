package com.sorapp.jowncms.jowncms.Middleware;

import com.sorapp.jowncms.jowncms.Function.Encript.EncriptService;
import com.sorapp.jowncms.jowncms.Models.users_tbl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Component
public class UserAuthApiCheckMiddleware implements HandlerInterceptor {

    private static final Logger logger = LoggerFactory.getLogger(UserAuthApiCheckMiddleware.class);
    private static final String AUTH_HEADER_NAME = "auth";
    private static final String USER_ATTRIBUTE = "authenticated_user";
    private static final String REQUIRED_USER_TYPE = "USER";

    // Paths that don't require authentication
    private static final List<String> EXCLUDED_PATHS = Arrays.asList(
            "/Login", "/Register", "/api/public", "/health"
    );

    @Autowired
    private EncriptService encryptionService;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
            throws IOException {

        try {
            // Check if path is excluded from authentication
            String requestPath = request.getRequestURI();
            if (isPathExcluded(requestPath)) {
                logger.debug("Path excluded from authentication: {}", requestPath);
                return true;
            }

            // Get auth header
            String authHeader = request.getHeader(AUTH_HEADER_NAME);

            // Check if auth header is missing
            if (authHeader == null) {
                logger.debug("No auth header found, returning unauthorized");
                sendErrorResponse(response, HttpServletResponse.SC_NON_AUTHORITATIVE_INFORMATION,
                        "401", "You Not Authorized.");
                return false;
            }

            // Authenticate user
            users_tbl user = authenticateUser(authHeader);

            if (user != null) {
                // Store user in request scope
                request.setAttribute(USER_ATTRIBUTE, user);
                logger.debug("User authenticated successfully: {}", user.getUsername());
                return true;
            } else {
                logger.warn("Authentication failed - user access denied");
                sendErrorResponse(response, HttpServletResponse.SC_FORBIDDEN,
                        "403", "You Not Access to This Section.");
                return false;
            }

        } catch (Exception e) {
            logger.error("Unexpected error in authentication middleware", e);
            sendErrorResponse(response, HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "500", "Internal Server Error.");
            return false;
        }
    }

    private boolean isPathExcluded(String requestPath) {
        return EXCLUDED_PATHS.stream()
                .anyMatch(excludedPath -> requestPath.startsWith(excludedPath));
    }

    private users_tbl authenticateUser(String encryptedAuth) {
        try {
            String decryptedJson = encryptionService.DEC(encryptedAuth);

            if (decryptedJson == null || decryptedJson.trim().isEmpty()) {
                logger.warn("Decrypted auth data is empty");
                return null;
            }

            users_tbl user = new users_tbl().FromJson(decryptedJson);

            if (isValidUser(user)) {
                return user;
            } else {
                logger.warn("Invalid user data or insufficient permissions");
                return null;
            }

        } catch (Exception e) {
            logger.error("Error during user authentication", e);
            return null;
        }
    }

    private boolean isValidUser(users_tbl user) {
        return user != null
                && user.getUser_type() != null
                && user.getUser_type().contains(REQUIRED_USER_TYPE)
                && user.getUsername() != null
                && !user.getUsername().trim().isEmpty();
    }

    private void sendErrorResponse(HttpServletResponse response, int httpStatus,
                                   String status, String statusMessage) throws IOException {
        response.setStatus(httpStatus);
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        // Simple JSON response without escaping issues
        String jsonResponse = String.format(
                "{\"status\":\"%s\",\"status_message\":\"%s\"}",
                status, statusMessage.replace("\"", "\\\"")
        );

        response.getWriter().write(jsonResponse);
        response.getWriter().flush();
    }

    // Utility method to get authenticated user from request (matches your existing pattern)
    public static users_tbl UserAuth(HttpServletRequest request) {
        return (users_tbl) request.getAttribute(USER_ATTRIBUTE);
    }
}
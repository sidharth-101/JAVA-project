package com.campus.sports.controller;

import com.campus.sports.model.User;
import com.campus.sports.server.HttpSessionManager;
import com.campus.sports.server.HttpSessionManager.HttpSession;

/**
 * Phase 4: Server-Side Integration and Execution (CLO2, CLO3)
 * Handles logout and session invalidation.
 */
public class LogoutServlet {

    /**
     * Invalidate session and clear authentication context.
     */
    public String processLogout(String sessionId) {
        if (sessionId != null) {
            HttpSession session = HttpSessionManager.getSession(sessionId);
            if (session != null) {
                User user = (User) session.getAttribute("currentUser");
                String name = user != null ? user.getFullName() : "User";
                session.invalidate(); // Phase 4 requirement: session invalidation
                HttpSessionManager.invalidateSession(sessionId);
                return String.format("{\"success\":true,\"message\":\"Goodbye %s, your session has been safely terminated.\"}", name);
            }
        }
        return "{\"success\":true,\"message\":\"Session ended.\"}";
    }
}

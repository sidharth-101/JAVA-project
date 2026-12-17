package com.campus.sports.controller;

import com.campus.sports.model.User;
import com.campus.sports.server.HttpSessionManager;
import com.campus.sports.server.HttpSessionManager.HttpSession;
import com.campus.sports.service.SportsService;

/**
 * Phase 4: Server-Side Integration and Execution (CLO2, CLO3)
 * Protects Dashboard access, ensuring only authenticated sessions
 * can access campus sports management operations.
 */
public class DashboardServlet {

    private final SportsService sportsService;

    public DashboardServlet(SportsService sportsService) {
        this.sportsService = sportsService;
    }

    /**
     * Checks session validity and returns protected dashboard summary.
     */
    public String getProtectedDashboard(String sessionId) {
        HttpSession session = HttpSessionManager.getSession(sessionId);

        // Phase 4: Restrict dashboard access without login
        if (session == null || !session.isValid() || session.getAttribute("currentUser") == null) {
            return "{\"authenticated\":false,\"error\":\"ACCESS_DENIED: Please login to access the protected sports management dashboard.\"}";
        }

        User currentUser = (User) session.getAttribute("currentUser");
        int totalPlayers = sportsService.getAllPlayers().size();
        int totalTeams = sportsService.getAllTeams().size();
        int totalFixtures = sportsService.getAllFixtures().size();

        return String.format(
            "{\"authenticated\":true,\"user\":%s,\"stats\":{\"players\":%d,\"teams\":%d,\"fixtures\":%d,\"sportsCount\":6},\"message\":\"Authorized Session: Access Granted\"}",
            currentUser.toJson(), totalPlayers, totalTeams, totalFixtures
        );
    }
}

package com.campus.sports.server;

import com.campus.sports.controller.AuthServlet;
import com.campus.sports.controller.DashboardServlet;
import com.campus.sports.controller.LogoutServlet;
import com.campus.sports.model.Player;
import com.campus.sports.service.SportsService;
import com.campus.sports.service.UserService;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;

import java.io.*;
import java.net.InetSocketAddress;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;

/**
 * Phase 4: Server-Side Deployment & Execution (CLO1, CLO2, CLO3)
 * High-performance embedded Java HTTP Server that routes web requests
 * to Servlets, manages sessions, and serves frontend assets.
 */
public class SportsAppServer {

    private final int port;
    private final UserService userService;
    private final SportsService sportsService;
    private final AuthServlet authServlet;
    private final LogoutServlet logoutServlet;
    private final DashboardServlet dashboardServlet;

    public SportsAppServer(int port, UserService userService, SportsService sportsService) {
        this.port = port;
        this.userService = userService;
        this.sportsService = sportsService;
        this.authServlet = new AuthServlet(userService);
        this.logoutServlet = new LogoutServlet();
        this.dashboardServlet = new DashboardServlet(sportsService);
    }

    public void start() throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);

        // API Endpoints connecting to Servlets
        server.createContext("/api/auth/login", new LoginHandler());
        server.createContext("/api/auth/register", new RegisterHandler());
        server.createContext("/api/auth/logout", new LogoutHandler());
        server.createContext("/api/dashboard", new DashboardHandler());
        server.createContext("/api/sports/data", new SportsDataHandler());
        server.createContext("/api/sports/player/add", new AddPlayerHandler());

        // Static Web Asset Handler
        server.createContext("/", new StaticResourceHandler());

        server.setExecutor(null);
        server.start();

        System.out.println("===============================================================================");
        System.out.println("  CAMPUS SPORTS TEAM MANAGEMENT SYSTEM [26MCA1L211: JAVA & WEB PRACTICAL]");
        System.out.println("===============================================================================");
        System.out.println(">> Web Application Online at: http://localhost:" + port);
        System.out.println(">> Serving Phase 1 (OOP), Phase 2 (Reliability), Phase 3 (Web), Phase 4 (Server)");
        System.out.println("===============================================================================\n");
    }

    // ==========================================
    // SERVLET HANDLER BRIDGES
    // ==========================================

    private class LoginHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            addCorsHeaders(exchange);
            if ("OPTIONS".equalsIgnoreCase(exchange.getRequestMethod())) {
                exchange.sendResponseHeaders(204, -1);
                return;
            }

            Map<String, String> params = parseRequestParams(exchange);
            String[] outSession = new String[1];
            String responseJson = authServlet.processLogin(params, outSession);

            if (outSession[0] != null) {
                exchange.getResponseHeaders().set("Set-Cookie", "JSESSIONID=" + outSession[0] + "; Path=/; HttpOnly");
            }
            sendJsonResponse(exchange, 200, responseJson);
        }
    }

    private class RegisterHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            addCorsHeaders(exchange);
            if ("OPTIONS".equalsIgnoreCase(exchange.getRequestMethod())) {
                exchange.sendResponseHeaders(204, -1);
                return;
            }

            Map<String, String> params = parseRequestParams(exchange);
            String responseJson = authServlet.processRegistration(params);
            sendJsonResponse(exchange, 200, responseJson);
        }
    }

    private class LogoutHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            addCorsHeaders(exchange);
            String sessionId = extractSessionId(exchange);
            String responseJson = logoutServlet.processLogout(sessionId);
            exchange.getResponseHeaders().set("Set-Cookie", "JSESSIONID=; Path=/; Max-Age=0");
            sendJsonResponse(exchange, 200, responseJson);
        }
    }

    private class DashboardHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            addCorsHeaders(exchange);
            String sessionId = extractSessionId(exchange);
            String responseJson = dashboardServlet.getProtectedDashboard(sessionId);
            sendJsonResponse(exchange, 200, responseJson);
        }
    }

    private class SportsDataHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            addCorsHeaders(exchange);
            String json = sportsService.exportAllDataAsJson();
            sendJsonResponse(exchange, 200, json);
        }
    }

    private class AddPlayerHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            addCorsHeaders(exchange);
            Map<String, String> p = parseRequestParams(exchange);
            
            String name = p.getOrDefault("name", "Student Athlete");
            String sport = p.getOrDefault("sport", "Football");
            int jersey = Integer.parseInt(p.getOrDefault("jersey", "99"));
            String pos = p.getOrDefault("position", "Forward");
            String dept = p.getOrDefault("dept", "MCA");
            int year = Integer.parseInt(p.getOrDefault("year", "1"));
            int matches = Integer.parseInt(p.getOrDefault("matches", "5"));
            int stats = Integer.parseInt(p.getOrDefault("stats", "10"));
            String fit = p.getOrDefault("fitness", "Match Fit");
            boolean captain = Boolean.parseBoolean(p.getOrDefault("captain", "false"));
            String ach = p.getOrDefault("achievements", "Campus Tryout Selection");
            String avatar = "https://images.unsplash.com/photo-1534528741775-53994a69daeb?auto=format&fit=crop&w=400&q=80";

            int nextId = sportsService.getAllPlayers().size() + 101;
            Player newP = new Player(nextId, name, sport, jersey, pos, dept, year, matches, stats, fit, captain, ach, avatar);
            sportsService.addPlayer(newP);

            sendJsonResponse(exchange, 200, "{\"success\":true,\"player\":" + newP.toJson() + "}");
        }
    }

    private class StaticResourceHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String uriPath = exchange.getRequestURI().getPath();
            if (uriPath.equals("/") || uriPath.isEmpty()) {
                uriPath = "/index.html";
            }

            Path filePath = Paths.get("web", uriPath.replaceFirst("^/", ""));
            if (!Files.exists(filePath) || Files.isDirectory(filePath)) {
                filePath = Paths.get(uriPath.replaceFirst("^/", ""));
            }

            if (Files.exists(filePath) && !Files.isDirectory(filePath)) {
                byte[] bytes = Files.readAllBytes(filePath);
                exchange.getResponseHeaders().set("Content-Type", getMimeType(filePath.toString()));
                exchange.sendResponseHeaders(200, bytes.length);
                OutputStream os = exchange.getResponseBody();
                os.write(bytes);
                os.close();
            } else {
                // Fallback to embedded index
                Path fallback = Paths.get("web", "index.html");
                if (Files.exists(fallback)) {
                    byte[] bytes = Files.readAllBytes(fallback);
                    exchange.getResponseHeaders().set("Content-Type", "text/html; charset=utf-8");
                    exchange.sendResponseHeaders(200, bytes.length);
                    OutputStream os = exchange.getResponseBody();
                    os.write(bytes);
                    os.close();
                } else {
                    String msg = "<h1>Campus Sports Server Running</h1><p>Endpoint: " + uriPath + " not found.</p>";
                    exchange.sendResponseHeaders(404, msg.length());
                    exchange.getResponseBody().write(msg.getBytes());
                    exchange.getResponseBody().close();
                }
            }
        }
    }

    // Helper functions
    private void sendJsonResponse(HttpExchange exchange, int status, String json) throws IOException {
        byte[] bytes = json.getBytes(StandardCharsets.UTF_8);
        exchange.getResponseHeaders().set("Content-Type", "application/json; charset=utf-8");
        exchange.sendResponseHeaders(status, bytes.length);
        OutputStream os = exchange.getResponseBody();
        os.write(bytes);
        os.close();
    }

    private void addCorsHeaders(HttpExchange exchange) {
        exchange.getResponseHeaders().set("Access-Control-Allow-Origin", "*");
        exchange.getResponseHeaders().set("Access-Control-Allow-Methods", "GET, POST, OPTIONS");
        exchange.getResponseHeaders().set("Access-Control-Allow-Headers", "Content-Type, Authorization, Cookie");
    }

    private Map<String, String> parseRequestParams(HttpExchange exchange) throws IOException {
        Map<String, String> params = new HashMap<>();

        // Parse query string (GET)
        String query = exchange.getRequestURI().getQuery();
        if (query != null) parseUrlEncoded(query, params);

        // Parse body (POST)
        if ("POST".equalsIgnoreCase(exchange.getRequestMethod())) {
            InputStream is = exchange.getRequestBody();
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            byte[] buf = new byte[1024];
            int read;
            while ((read = is.read(buf)) != -1) baos.write(buf, 0, read);
            String body = baos.toString(StandardCharsets.UTF_8);
            if (!body.isEmpty()) {
                if (body.startsWith("{") && body.endsWith("}")) {
                    parseSimpleJson(body, params);
                } else {
                    parseUrlEncoded(body, params);
                }
            }
        }
        return params;
    }

    private void parseUrlEncoded(String data, Map<String, String> map) {
        String[] pairs = data.split("&");
        for (String pair : pairs) {
            String[] kv = pair.split("=");
            if (kv.length == 2) {
                try {
                    map.put(URLDecoder.decode(kv[0], "UTF-8"), URLDecoder.decode(kv[1], "UTF-8"));
                } catch (Exception ignored) {}
            }
        }
    }

    private void parseSimpleJson(String json, Map<String, String> map) {
        String trimmed = json.trim().replaceAll("^\\{|\\}$", "");
        String[] parts = trimmed.split(",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)");
        for (String p : parts) {
            String[] kv = p.split(":(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)");
            if (kv.length == 2) {
                String k = kv[0].trim().replaceAll("^\"|\"$", "");
                String v = kv[1].trim().replaceAll("^\"|\"$", "");
                map.put(k, v);
            }
        }
    }

    private String extractSessionId(HttpExchange exchange) {
        // Try Authorization Header first
        String auth = exchange.getRequestHeaders().getFirst("Authorization");
        if (auth != null && auth.startsWith("Bearer ")) {
            return auth.substring(7).trim();
        }

        // Try Cookie
        String cookie = exchange.getRequestHeaders().getFirst("Cookie");
        if (cookie != null) {
            for (String c : cookie.split(";")) {
                String[] pair = c.trim().split("=");
                if (pair.length == 2 && "JSESSIONID".equalsIgnoreCase(pair[0])) {
                    return pair[1];
                }
            }
        }

        // Try Query parameter
        String query = exchange.getRequestURI().getQuery();
        if (query != null && query.contains("sessionId=")) {
            for (String q : query.split("&")) {
                if (q.startsWith("sessionId=")) return q.substring(10);
            }
        }

        return null;
    }

    private String getMimeType(String path) {
        if (path.endsWith(".html")) return "text/html; charset=utf-8";
        if (path.endsWith(".css")) return "text/css; charset=utf-8";
        if (path.endsWith(".js")) return "application/javascript; charset=utf-8";
        if (path.endsWith(".json")) return "application/json; charset=utf-8";
        if (path.endsWith(".png")) return "image/png";
        if (path.endsWith(".jpg") || path.endsWith(".jpeg")) return "image/jpeg";
        if (path.endsWith(".svg")) return "image/svg+xml";
        return "text/plain";
    }
}

package com.campus.sports.server;

import java.io.Serializable;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Phase 4: Server-Side Integration and Execution (CLO2, CLO3)
 * Provides genuine HttpSession management, session tracking,
 * attribute storage, and session invalidation.
 */
public class HttpSessionManager {

    public static class HttpSession implements Serializable {
        private static final long serialVersionUID = 1L;

        private final String sessionId;
        private final long creationTime;
        private long lastAccessedTime;
        private final Map<String, Object> attributes = new ConcurrentHashMap<>();
        private boolean isValid = true;

        public HttpSession(String sessionId) {
            this.sessionId = sessionId;
            this.creationTime = System.currentTimeMillis();
            this.lastAccessedTime = creationTime;
        }

        public String getId() { return sessionId; }
        public long getCreationTime() { return creationTime; }
        public long getLastAccessedTime() { return lastAccessedTime; }

        public void setAttribute(String name, Object value) {
            if (!isValid) throw new IllegalStateException("Session is already invalidated!");
            if (value == null) attributes.remove(name);
            else attributes.put(name, value);
            this.lastAccessedTime = System.currentTimeMillis();
        }

        public Object getAttribute(String name) {
            if (!isValid) throw new IllegalStateException("Session is already invalidated!");
            this.lastAccessedTime = System.currentTimeMillis();
            return attributes.get(name);
        }

        public void removeAttribute(String name) {
            if (!isValid) throw new IllegalStateException("Session is already invalidated!");
            attributes.remove(name);
            this.lastAccessedTime = System.currentTimeMillis();
        }

        public void invalidate() {
            this.isValid = false;
            this.attributes.clear();
        }

        public boolean isValid() { return isValid; }
    }

    private static final Map<String, HttpSession> sessions = new ConcurrentHashMap<>();

    public static HttpSession createSession() {
        String id = "JSESSIONID_" + UUID.randomUUID().toString().substring(0, 12);
        HttpSession session = new HttpSession(id);
        sessions.put(id, session);
        return session;
    }

    public static HttpSession getSession(String sessionId) {
        if (sessionId == null) return null;
        HttpSession session = sessions.get(sessionId);
        if (session != null && !session.isValid()) {
            sessions.remove(sessionId);
            return null;
        }
        return session;
    }

    public static void invalidateSession(String sessionId) {
        if (sessionId != null) {
            HttpSession s = sessions.remove(sessionId);
            if (s != null) s.invalidate();
        }
    }
}

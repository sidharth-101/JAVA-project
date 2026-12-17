package com.campus.sports.model;

import java.io.Serializable;

/**
 * Represents an inter-college tournament or friendly match fixture.
 */
public class MatchFixture implements Serializable {
    private static final long serialVersionUID = 1L;

    private int fixtureId;
    private String tournamentName;  // e.g. "State Inter-University Championship 2026"
    private String sport;
    private String homeTeam;
    private String opponentTeam;
    private String matchDate;
    private String venue;
    private String status;          // "UPCOMING", "LIVE", "COMPLETED"
    private String scoreOrResult;

    public MatchFixture() {}

    public MatchFixture(int fixtureId, String tournamentName, String sport, 
                        String homeTeam, String opponentTeam, String matchDate, 
                        String venue, String status, String scoreOrResult) {
        this.fixtureId = fixtureId;
        this.tournamentName = tournamentName;
        this.sport = sport;
        this.homeTeam = homeTeam;
        this.opponentTeam = opponentTeam;
        this.matchDate = matchDate;
        this.venue = venue;
        this.status = status;
        this.scoreOrResult = scoreOrResult;
    }

    public int getFixtureId() { return fixtureId; }
    public String getTournamentName() { return tournamentName; }
    public String getSport() { return sport; }
    public String getHomeTeam() { return homeTeam; }
    public String getOpponentTeam() { return opponentTeam; }
    public String getMatchDate() { return matchDate; }
    public String getVenue() { return venue; }
    public String getStatus() { return status; }
    public String getScoreOrResult() { return scoreOrResult; }

    public String toJson() {
        return String.format(
            "{\"fixtureId\":%d,\"tournament\":\"%s\",\"sport\":\"%s\",\"home\":\"%s\",\"opponent\":\"%s\",\"date\":\"%s\",\"venue\":\"%s\",\"status\":\"%s\",\"result\":\"%s\"}",
            fixtureId, escape(tournamentName), escape(sport), escape(homeTeam), 
            escape(opponentTeam), escape(matchDate), escape(venue), escape(status), escape(scoreOrResult)
        );
    }

    private String escape(String s) {
        return s == null ? "" : s.replace("\"", "\\\"");
    }
}

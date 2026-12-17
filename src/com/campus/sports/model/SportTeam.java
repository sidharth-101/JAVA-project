package com.campus.sports.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a varsity sports team on campus.
 */
public class SportTeam implements Serializable {
    private static final long serialVersionUID = 1L;

    private int teamId;
    private String teamName;        // e.g. "Titan Strikers", "Campus Knights"
    private String sportCategory;   // "Football", "Basketball", "Cricket", "Badminton", "Volleyball", "Athletics"
    private String coachName;
    private String captainName;
    private String homeGround;
    private int titlesWon;
    private List<Player> roster;

    public SportTeam() {
        this.roster = new ArrayList<>();
    }

    public SportTeam(int teamId, String teamName, String sportCategory, 
                     String coachName, String captainName, String homeGround, int titlesWon) {
        this.teamId = teamId;
        this.teamName = teamName;
        this.sportCategory = sportCategory;
        this.coachName = coachName;
        this.captainName = captainName;
        this.homeGround = homeGround;
        this.titlesWon = titlesWon;
        this.roster = new ArrayList<>();
    }

    public int getTeamId() { return teamId; }
    public void setTeamId(int teamId) { this.teamId = teamId; }

    public String getTeamName() { return teamName; }
    public void setTeamName(String teamName) { this.teamName = teamName; }

    public String getSportCategory() { return sportCategory; }
    public void setSportCategory(String sportCategory) { this.sportCategory = sportCategory; }

    public String getCoachName() { return coachName; }
    public void setCoachName(String coachName) { this.coachName = coachName; }

    public String getCaptainName() { return captainName; }
    public void setCaptainName(String captainName) { this.captainName = captainName; }

    public String getHomeGround() { return homeGround; }
    public void setHomeGround(String homeGround) { this.homeGround = homeGround; }

    public int getTitlesWon() { return titlesWon; }
    public void setTitlesWon(int titlesWon) { this.titlesWon = titlesWon; }

    public List<Player> getRoster() { return roster; }
    public void setRoster(List<Player> roster) { this.roster = roster; }

    public void addPlayer(Player player) {
        this.roster.add(player);
    }

    public String toJson() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("{\"teamId\":%d,\"name\":\"%s\",\"sport\":\"%s\",\"coach\":\"%s\",\"captain\":\"%s\",\"venue\":\"%s\",\"titles\":%d,\"membersCount\":%d}",
                teamId, escape(teamName), escape(sportCategory), escape(coachName), 
                escape(captainName), escape(homeGround), titlesWon, roster.size()));
        return sb.toString();
    }

    private String escape(String s) {
        return s == null ? "" : s.replace("\"", "\\\"");
    }
}

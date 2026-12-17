package com.campus.sports.model;

import java.io.Serializable;

/**
 * Represents a student athlete profile in the Campus Sports Management System.
 */
public class Player implements Serializable {
    private static final long serialVersionUID = 1L;

    private int playerId;
    private String fullName;
    private String sport;           // "Football", "Basketball", "Cricket", "Badminton", "Volleyball", "Athletics"
    private int jerseyNumber;
    private String position;        // e.g. "Striker", "Point Guard", "Fast Bowler"
    private String department;      // e.g. "MCA", "B.Tech CSE", "MBA", "ECE"
    private int academicYear;       // 1, 2, 3, 4
    private int matchesPlayed;
    private int statsScore;         // Goals / Points / Runs / Medals
    private String fitnessStatus;   // "Match Fit", "Minor Strain", "Active Recovery"
    private boolean isCaptain;
    private String achievements;
    private String avatarUrl;

    public Player() {}

    public Player(int playerId, String fullName, String sport, int jerseyNumber, 
                  String position, String department, int academicYear, int matchesPlayed, 
                  int statsScore, String fitnessStatus, boolean isCaptain, String achievements, String avatarUrl) {
        this.playerId = playerId;
        this.fullName = fullName;
        this.sport = sport;
        this.jerseyNumber = jerseyNumber;
        this.position = position;
        this.department = department;
        this.academicYear = academicYear;
        this.matchesPlayed = matchesPlayed;
        this.statsScore = statsScore;
        this.fitnessStatus = fitnessStatus;
        this.isCaptain = isCaptain;
        this.achievements = achievements;
        this.avatarUrl = avatarUrl;
    }

    public int getPlayerId() { return playerId; }
    public void setPlayerId(int playerId) { this.playerId = playerId; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getSport() { return sport; }
    public void setSport(String sport) { this.sport = sport; }

    public int getJerseyNumber() { return jerseyNumber; }
    public void setJerseyNumber(int jerseyNumber) { this.jerseyNumber = jerseyNumber; }

    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public int getAcademicYear() { return academicYear; }
    public void setAcademicYear(int academicYear) { this.academicYear = academicYear; }

    public int getMatchesPlayed() { return matchesPlayed; }
    public void setMatchesPlayed(int matchesPlayed) { this.matchesPlayed = matchesPlayed; }

    public int getStatsScore() { return statsScore; }
    public void setStatsScore(int statsScore) { this.statsScore = statsScore; }

    public String getFitnessStatus() { return fitnessStatus; }
    public void setFitnessStatus(String fitnessStatus) { this.fitnessStatus = fitnessStatus; }

    public boolean isCaptain() { return isCaptain; }
    public void setCaptain(boolean captain) { isCaptain = captain; }

    public String getAchievements() { return achievements; }
    public void setAchievements(String achievements) { this.achievements = achievements; }

    public String getAvatarUrl() { return avatarUrl; }
    public void setAvatarUrl(String avatarUrl) { this.avatarUrl = avatarUrl; }

    public String toJson() {
        return String.format(
            "{\"playerId\":%d,\"name\":\"%s\",\"sport\":\"%s\",\"jersey\":%d,\"position\":\"%s\",\"dept\":\"%s\",\"year\":%d,\"matches\":%d,\"stats\":%d,\"fitness\":\"%s\",\"captain\":%b,\"achievements\":\"%s\",\"avatar\":\"%s\"}",
            playerId, escape(fullName), escape(sport), jerseyNumber, escape(position), 
            escape(department), academicYear, matchesPlayed, statsScore, escape(fitnessStatus), 
            isCaptain, escape(achievements), escape(avatarUrl)
        );
    }

    private String escape(String s) {
        return s == null ? "" : s.replace("\"", "\\\"");
    }
}

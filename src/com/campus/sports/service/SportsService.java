package com.campus.sports.service;

import com.campus.sports.model.MatchFixture;
import com.campus.sports.model.Player;
import com.campus.sports.model.SportTeam;

import java.util.List;

/**
 * Service interface for managing campus sports, teams, rosters, and match schedules.
 */
public interface SportsService {
    List<Player> getAllPlayers();
    List<Player> getPlayersBySport(String sport);
    Player getPlayerById(int playerId);
    void addPlayer(Player player);

    List<SportTeam> getAllTeams();
    SportTeam getTeamById(int teamId);

    List<MatchFixture> getAllFixtures();
    void addFixture(MatchFixture fixture);

    String exportAllDataAsJson();
}

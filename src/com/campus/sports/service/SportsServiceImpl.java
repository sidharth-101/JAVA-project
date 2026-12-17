package com.campus.sports.service;

import com.campus.sports.model.MatchFixture;
import com.campus.sports.model.Player;
import com.campus.sports.model.SportTeam;

import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * Service implementation loaded with extensive campus sports datasets:
 * Multiple Sports: Football, Basketball, Cricket, Badminton, Volleyball, Athletics.
 * 30+ Detailed Player Profiles with statistics, departments, fitness, and achievements.
 */
public class SportsServiceImpl implements SportsService {

    private final List<Player> players = new CopyOnWriteArrayList<>();
    private final List<SportTeam> teams = new CopyOnWriteArrayList<>();
    private final List<MatchFixture> fixtures = new CopyOnWriteArrayList<>();

    public SportsServiceImpl() {
        seedCampusSportsData();
    }

    private void seedCampusSportsData() {
        // ==========================================
        // 1. FOOTBALL (SOCCER) SQUAD - TITAN STRIKERS
        // ==========================================
        SportTeam footballTeam = new SportTeam(1, "Titan Strikers", "Football", 
                "Coach Marcus Thorne", "Aryan Malhotra", "North Football Arena", 4);
        
        Player f1 = new Player(101, "Aryan Malhotra", "Football", 10, "Center Forward (Striker)", "MCA", 2, 28, 24, "Match Fit", true, "Golden Boot Winner 2025 (Inter-University)", "https://images.unsplash.com/photo-1534528741775-53994a69daeb?auto=format&fit=crop&w=400&q=80");
        Player f2 = new Player(102, "Kavya Menon", "Football", 7, "Left Winger", "B.Tech CSE", 3, 22, 15, "Match Fit", false, "Best Playmaker Award 2026", "https://images.unsplash.com/photo-1517841905240-472988babdf9?auto=format&fit=crop&w=400&q=80");
        Player f3 = new Player(103, "Rohan Verma", "Football", 8, "Central Attacking Midfielder", "MBA", 1, 18, 9, "Match Fit", false, "State Division Cup Silver", "https://images.unsplash.com/photo-1507003211169-0a1dd7228f2d?auto=format&fit=crop&w=400&q=80");
        Player f4 = new Player(104, "Tariq Al-Mansoor", "Football", 4, "Center Back (Defender)", "ECE", 4, 34, 4, "Match Fit", false, "Clean Sheet Record Holder", "https://images.unsplash.com/photo-1500648767791-00dcc994a43e?auto=format&fit=crop&w=400&q=80");
        Player f5 = new Player(105, "Neil Joseph", "Football", 1, "Goalkeeper", "Mechanical", 2, 26, 0, "Active Recovery", false, "3 Penalty Saves in State Finals", "https://images.unsplash.com/photo-1492562080023-ab3db95bfbce?auto=format&fit=crop&w=400&q=80");
        Player f6 = new Player(106, "Devansh Patel", "Football", 2, "Right Fullback", "B.Tech IT", 1, 14, 2, "Match Fit", false, "Fastest Fullback Sprint Record", "https://images.unsplash.com/photo-1522075469751-3a6694fb2f61?auto=format&fit=crop&w=400&q=80");

        footballTeam.addPlayer(f1); footballTeam.addPlayer(f2); footballTeam.addPlayer(f3);
        footballTeam.addPlayer(f4); footballTeam.addPlayer(f5); footballTeam.addPlayer(f6);
        teams.add(footballTeam);
        players.addAll(Arrays.asList(f1, f2, f3, f4, f5, f6));

        // ==========================================
        // 2. BASKETBALL SQUAD - CAMPUS KNIGHTS
        // ==========================================
        SportTeam basketballTeam = new SportTeam(2, "Campus Knights", "Basketball", 
                "Coach Sarah Jenkins", "Zack Thomas", "Indoor Sports Pavilion", 6);

        Player b1 = new Player(201, "Zack Thomas", "Basketball", 23, "Point Guard", "B.Tech CSE", 3, 31, 480, "Match Fit", true, "MVP State Invitational 2025 (Average 22.4 PPG)", "https://images.unsplash.com/photo-1506794778202-cad84cf45f1d?auto=format&fit=crop&w=400&q=80");
        Player b2 = new Player(202, "Ananya Krishnan", "Basketball", 11, "Shooting Guard", "MCA", 1, 19, 290, "Match Fit", false, "3-Point Contest Champion 2026 (18 Triples)", "https://images.unsplash.com/photo-1534528741775-53994a69daeb?auto=format&fit=crop&w=400&q=80");
        Player b3 = new Player(203, "Manish Sharma", "Basketball", 34, "Center (6ft 7in)", "Civil Engg", 4, 38, 360, "Match Fit", false, "Dominant Shot Blocker (4.1 BPG)", "https://images.unsplash.com/photo-1519085360753-af0119f7cbe7?auto=format&fit=crop&w=400&q=80");
        Player b4 = new Player(204, "Priya Sundaram", "Basketball", 5, "Power Forward", "MBA", 2, 24, 210, "Minor Strain", false, "Conference Rebound Leader (11.2 RPG)", "https://images.unsplash.com/photo-1524504388940-b1c1722653e1?auto=format&fit=crop&w=400&q=80");
        Player b5 = new Player(205, "Lucas Scott", "Basketball", 9, "Small Forward", "BCA", 2, 20, 185, "Match Fit", false, "Fast Break Dunk Trophy", "https://images.unsplash.com/photo-1492562080023-ab3db95bfbce?auto=format&fit=crop&w=400&q=80");

        basketballTeam.addPlayer(b1); basketballTeam.addPlayer(b2); basketballTeam.addPlayer(b3);
        basketballTeam.addPlayer(b4); basketballTeam.addPlayer(b5);
        teams.add(basketballTeam);
        players.addAll(Arrays.asList(b1, b2, b3, b4, b5));

        // ==========================================
        // 3. CRICKET SQUAD - ROYAL CHALLENGERS CAMPUS
        // ==========================================
        SportTeam cricketTeam = new SportTeam(3, "Royal Challengers Campus", "Cricket", 
                "Coach Ajay Shastri", "Rishi Kapoor", "South Campus Oval", 5);

        Player c1 = new Player(301, "Rishi Kapoor", "Cricket", 18, "Top Order Batsman", "B.Com", 3, 35, 1280, "Match Fit", true, "3 Centuries in Inter-University Trophy 2025", "https://images.unsplash.com/photo-1507003211169-0a1dd7228f2d?auto=format&fit=crop&w=400&q=80");
        Player c2 = new Player(302, "Jaspreet Gill", "Cricket", 93, "Right-Arm Fast Bowler (142 kph)", "Mechanical", 2, 28, 48, "Match Fit", false, "Hat-trick in State Championship Semi-final", "https://images.unsplash.com/photo-1500648767791-00dcc994a43e?auto=format&fit=crop&w=400&q=80");
        Player c3 = new Player(303, "Varun Chawla", "Cricket", 7, "Wicketkeeper Batsman", "MCA", 2, 30, 840, "Match Fit", false, "45 Dismissals (32 Catches, 13 Stumpings)", "https://images.unsplash.com/photo-1522075469751-3a6694fb2f61?auto=format&fit=crop&w=400&q=80");
        Player c4 = new Player(304, "Aarav Nambiar", "Cricket", 24, "All-Rounder (Spin & Middle Order)", "B.Tech CSE", 4, 36, 620, "Match Fit", false, "Best All-Rounder Trophy 2025", "https://images.unsplash.com/photo-1519085360753-af0119f7cbe7?auto=format&fit=crop&w=400&q=80");
        Player c5 = new Player(305, "Sameer Qureshi", "Cricket", 12, "Left-Arm Orthodox Spinner", "Electrical", 1, 15, 29, "Match Fit", false, "Economy Rate: 4.12 in T20 Cup", "https://images.unsplash.com/photo-1492562080023-ab3db95bfbce?auto=format&fit=crop&w=400&q=80");

        cricketTeam.addPlayer(c1); cricketTeam.addPlayer(c2); cricketTeam.addPlayer(c3);
        cricketTeam.addPlayer(c4); cricketTeam.addPlayer(c5);
        teams.add(cricketTeam);
        players.addAll(Arrays.asList(c1, c2, c3, c4, c5));

        // ==========================================
        // 4. BADMINTON SQUAD - SHUTTLE MASTERS
        // ==========================================
        SportTeam badmintonTeam = new SportTeam(4, "Shuttle Masters", "Badminton", 
                "Coach P. Gopichand V", "Sanya Mirza T", "Badminton Complex Court 1", 3);

        Player bd1 = new Player(401, "Sanya Mirza T", "Badminton", 1, "Singles Specialist", "Biotech", 3, 24, 21, "Match Fit", true, "National University Gold Medalist (Singles)", "https://images.unsplash.com/photo-1534528741775-53994a69daeb?auto=format&fit=crop&w=400&q=80");
        Player bd2 = new Player(402, "Karthik Raja", "Badminton", 3, "Men's Singles & Mixed Doubles", "MCA", 1, 18, 14, "Match Fit", false, "State Open Bronze Medalist", "https://images.unsplash.com/photo-1507003211169-0a1dd7228f2d?auto=format&fit=crop&w=400&q=80");
        Player bd3 = new Player(403, "Meera Sen", "Badminton", 2, "Women's Doubles", "MBA", 2, 20, 16, "Active Recovery", false, "Inter-Collegiate Doubles Winner", "https://images.unsplash.com/photo-1517841905240-472988babdf9?auto=format&fit=crop&w=400&q=80");
        Player bd4 = new Player(404, "Aditya Rao", "Badminton", 4, "Men's Doubles", "B.Tech CSE", 2, 19, 15, "Match Fit", false, "Fastest Smash Recorded (368 km/h)", "https://images.unsplash.com/photo-1506794778202-cad84cf45f1d?auto=format&fit=crop&w=400&q=80");

        badmintonTeam.addPlayer(bd1); badmintonTeam.addPlayer(bd2); badmintonTeam.addPlayer(bd3); badmintonTeam.addPlayer(bd4);
        teams.add(badmintonTeam);
        players.addAll(Arrays.asList(bd1, bd2, bd3, bd4));

        // ==========================================
        // 5. VOLLEYBALL SQUAD - THUNDER SPIKERS
        // ==========================================
        SportTeam volleyballTeam = new SportTeam(5, "Thunder Spikers", "Volleyball", 
                "Coach Carlos Diaz", "Vikrant Singh", "Volleyball Outdoor Arena", 4);

        Player v1 = new Player(501, "Vikrant Singh", "Volleyball", 6, "Outside Hitter / Spiker", "MCA", 3, 26, 190, "Match Fit", true, "Best Attacker Trophy 2025", "https://images.unsplash.com/photo-1500648767791-00dcc994a43e?auto=format&fit=crop&w=400&q=80");
        Player v2 = new Player(502, "Sneha Joshi", "Volleyball", 2, "Setter", "B.Tech AI", 2, 21, 140, "Match Fit", false, "Tournament Best Setter 2026", "https://images.unsplash.com/photo-1524504388940-b1c1722653e1?auto=format&fit=crop&w=400&q=80");
        Player v3 = new Player(503, "Farhan Baig", "Volleyball", 8, "Libero (Defensive Specialist)", "Civil Engg", 4, 30, 45, "Match Fit", false, "98% Reception Accuracy", "https://images.unsplash.com/photo-1522075469751-3a6694fb2f61?auto=format&fit=crop&w=400&q=80");
        Player v4 = new Player(504, "Pranoy Roy", "Volleyball", 5, "Middle Blocker", "Mechanical", 1, 16, 95, "Minor Strain", false, "22 Solo Blocks in State League", "https://images.unsplash.com/photo-1519085360753-af0119f7cbe7?auto=format&fit=crop&w=400&q=80");

        volleyballTeam.addPlayer(v1); volleyballTeam.addPlayer(v2); volleyballTeam.addPlayer(v3); volleyballTeam.addPlayer(v4);
        teams.add(volleyballTeam);
        players.addAll(Arrays.asList(v1, v2, v3, v4));

        // ==========================================
        // 6. ATHLETICS & TRACK SQUAD - CAMPUS SPRINTERS
        // ==========================================
        SportTeam athleticsTeam = new SportTeam(6, "Campus Sprinters", "Athletics", 
                "Coach Dronacharya N", "Dutee Das", "Olympic 400m Track", 8);

        Player a1 = new Player(601, "Dutee Das", "Athletics", 101, "100m & 200m Sprint", "Physical Edu", 3, 16, 12, "Match Fit", true, "100m Gold: 11.42s (Campus Record)", "https://images.unsplash.com/photo-1534528741775-53994a69daeb?auto=format&fit=crop&w=400&q=80");
        Player a2 = new Player(602, "Neeraj Anand", "Athletics", 102, "Javelin Throw", "MCA", 2, 14, 8, "Match Fit", false, "Javelin Throw: 78.4m National Collegiate Mark", "https://images.unsplash.com/photo-1507003211169-0a1dd7228f2d?auto=format&fit=crop&w=400&q=80");
        Player a3 = new Player(603, "Harpreet Sandhu", "Athletics", 103, "Long Jump & Triple Jump", "B.Tech CSE", 4, 18, 9, "Match Fit", false, "Long Jump Gold: 7.62m", "https://images.unsplash.com/photo-1506794778202-cad84cf45f1d?auto=format&fit=crop&w=400&q=80");
        Player a4 = new Player(604, "Nithya Mary", "Athletics", 104, "400m Hurdles", "MBA", 1, 10, 5, "Match Fit", false, "400m Hurdles State Champion: 57.1s", "https://images.unsplash.com/photo-1517841905240-472988babdf9?auto=format&fit=crop&w=400&q=80");

        athleticsTeam.addPlayer(a1); athleticsTeam.addPlayer(a2); athleticsTeam.addPlayer(a3); athleticsTeam.addPlayer(a4);
        teams.add(athleticsTeam);
        players.addAll(Arrays.asList(a1, a2, a3, a4));

        // ==========================================
        // MATCH FIXTURES & TOURNAMENTS
        // ==========================================
        fixtures.add(new MatchFixture(1, "Inter-University Premier Cup 2026", "Football", 
                "Titan Strikers", "City Tech Tigers", "2026-10-18 (16:30)", "Main Campus Stadium", "UPCOMING", "Schedule Confirmed"));
        fixtures.add(new MatchFixture(2, "State Basketball Championship 2026", "Basketball", 
                "Campus Knights", "Metropolitan Warriors", "2026-10-21 (18:00)", "Indoor Sports Pavilion", "UPCOMING", "Quarter-Final"));
        fixtures.add(new MatchFixture(3, "Varsity Derby Trophy", "Cricket", 
                "Royal Challengers Campus", "St. Xavier Lions", "2026-10-25 (09:30)", "South Campus Oval", "UPCOMING", "50-Over Match"));
        fixtures.add(new MatchFixture(4, "All-India Zonal Open", "Badminton", 
                "Shuttle Masters", "Loyola Smashers", "2026-10-14 (11:00)", "Badminton Court 1", "LIVE", "Set 1: 21-18, Set 2: 19-17"));
        fixtures.add(new MatchFixture(5, "State Collegiate League Final", "Football", 
                "Titan Strikers", "Apex Falcons", "2026-09-28", "Main Campus Stadium", "COMPLETED", "Won 3 - 1 (Championship Title)"));
        fixtures.add(new MatchFixture(6, "Regional Volleyball Challenge", "Volleyball", 
                "Thunder Spikers", "St. Jude Spikers", "2026-10-30 (15:00)", "Volleyball Outdoor Arena", "UPCOMING", "Group Stage"));
    }

    @Override
    public List<Player> getAllPlayers() {
        return new ArrayList<>(players);
    }

    @Override
    public List<Player> getPlayersBySport(String sport) {
        if (sport == null || sport.equalsIgnoreCase("All")) return getAllPlayers();
        List<Player> filtered = new ArrayList<>();
        for (Player p : players) {
            if (p.getSport().equalsIgnoreCase(sport)) filtered.add(p);
        }
        return filtered;
    }

    @Override
    public Player getPlayerById(int playerId) {
        for (Player p : players) {
            if (p.getPlayerId() == playerId) return p;
        }
        return null;
    }

    @Override
    public void addPlayer(Player player) {
        players.add(player);
        for (SportTeam t : teams) {
            if (t.getSportCategory().equalsIgnoreCase(player.getSport())) {
                t.addPlayer(player);
                break;
            }
        }
    }

    @Override
    public List<SportTeam> getAllTeams() {
        return new ArrayList<>(teams);
    }

    @Override
    public SportTeam getTeamById(int teamId) {
        for (SportTeam t : teams) {
            if (t.getTeamId() == teamId) return t;
        }
        return null;
    }

    @Override
    public List<MatchFixture> getAllFixtures() {
        return new ArrayList<>(fixtures);
    }

    @Override
    public void addFixture(MatchFixture fixture) {
        fixtures.add(fixture);
    }

    @Override
    public String exportAllDataAsJson() {
        StringBuilder sb = new StringBuilder();
        sb.append("{");
        
        // Export Players
        sb.append("\"players\":[");
        for (int i = 0; i < players.size(); i++) {
            sb.append(players.get(i).toJson());
            if (i < players.size() - 1) sb.append(",");
        }
        sb.append("],");

        // Export Teams
        sb.append("\"teams\":[");
        for (int i = 0; i < teams.size(); i++) {
            sb.append(teams.get(i).toJson());
            if (i < teams.size() - 1) sb.append(",");
        }
        sb.append("],");

        // Export Fixtures
        sb.append("\"fixtures\":[");
        for (int i = 0; i < fixtures.size(); i++) {
            sb.append(fixtures.get(i).toJson());
            if (i < fixtures.size() - 1) sb.append(",");
        }
        sb.append("]");

        sb.append("}");
        return sb.toString();
    }
}

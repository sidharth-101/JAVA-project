# CAMPUS VARSITY | SPORTS TEAM MANAGEMENT SYSTEM

**Course:** 26MCA1L211 — Java and Web Programming Practical  
**Department:** Master of Computer Applications (MCA)  
**Course Instructors:** Mr. Jibin Jacob Mani & Dr. Sangeetha V  
**Student Topic:** Campus Sports Team Management System  

---

## 🏆 Project Overview
**Campus Varsity Sports Team Management System** is a full-stack, enterprise-grade university athletics administration platform. It combines a robust **Java SE backend** (OOP models, package structures, custom exceptions, interfaces, servlet controllers, and session management) with an authentic, modern **responsive web interface** (HTML5, CSS3, JavaScript) containing comprehensive data across multiple varsity sports disciplines.

---

## ⚡ How to Open and Run in VS Code

### 1. Open in VS Code
1. Open **Visual Studio Code**.
2. Click **File -> Open Folder...**
3. Select the folder:  
   `Desktop\Campus_Sports_Management`
4. The file explorer will display the entire project structure (`src/`, `web/`, `campus_sports_app.html`, `run_project.bat`).

---

### 2. How to Run the Project (3 Simple Methods)

#### **Method A: One-Click Windows Batch Script (Easiest)**
- In VS Code terminal or directly in Windows File Explorer:
- Double-click **`run_project.bat`**.
- Choose:
  - **`1`**: Compiles Java, launches the Web Server on `http://localhost:8080`, and opens your browser.
  - **`2`**: Runs the **Academic Automated Test Suite** verifying Phase 1, Phase 2, Phase 3, and Phase 4 with green checkmarks for your teacher.
  - **`3`**: Launches the CLI Interactive Management Console in the terminal.
  - **`4`**: Opens `campus_sports_app.html` directly in your browser.

#### **Method B: Built-in VS Code Tasks**
1. Press `Ctrl + Shift + P` (or `Cmd + Shift + P` on Mac).
2. Type **`Tasks: Run Task`** and press Enter.
3. Select any task:
   - `1. Compile Java Code`
   - `2. Run Sports Web Server (Port 8080)`
   - `3. Run Academic Test Suite (Phases 1-4)`
   - `4. Run Interactive CLI Menu`

#### **Method C: Terminal Command Line**
Open the integrated terminal in VS Code (`Ctrl + ~`) and run:
```powershell
# Step 1: Compile all Java classes
javac -encoding UTF-8 -d bin -sourcepath src src/com/campus/sports/Main.java

# Step 2: Start the Web Server (with Servlets & Session Manager)
java -cp bin com.campus.sports.server.SportsAppServer

# Step 3: Open your browser at
http://localhost:8080
```

---

## 🎓 Academic Syllabus Mapping (The 4 Phases)

| Phase | Syllabus Requirements | Implementation Details in Code |
|---|---|---|
| **Phase 1** | Project setup, User entity, attributes, constructors, getters/setters, methods, string validation using Java String methods (`trim`, `toLowerCase`, `contains`, regex). | • `com.campus.sports.model.User`<br>• String validations for username, institutional email format, Indian phone number, and password strength.<br>• `com.campus.sports.model.Player`, `SportTeam`, `MatchFixture`. |
| **Phase 2** | Package organization, interfaces, modular structure, custom exception handling. | • Modular packages: `model`, `service`, `exception`, `controller`, `server`.<br>• Interfaces: `UserService`, `SportsService`.<br>• Custom Exceptions: `ValidationException`, `InvalidCredentialsException`, `UserAlreadyExistsException`. |
| **Phase 3** | HTML forms for registration/login, CSS styling, client-side JavaScript validation, form submission handling, data export to JSON. | • `web/index.html` & `campus_sports_app.html`.<br>• Comprehensive forms with live JS validation (email syntax, password requirements).<br>• Dynamic roster filtering, modal player dossier.<br>• Full JSON exporter (`SportsServiceImpl.exportToJson()`). |
| **Phase 4** | Server-side integration, Servlets (`AuthServlet`, `DashboardServlet`, `LogoutServlet`), credential verification, `HttpSession` tracking, access-restricted dashboard, session invalidation on logout. | • `com.campus.sports.server.HttpSessionManager`: Implements Java `HttpSession` interface specs (`JSESSIONID`, `getAttribute`, `setAttribute`, `invalidate`).<br>• `AuthServlet`: Validates credentials, sets user session.<br>• `DashboardServlet`: Rejects unauthorized access without active session.<br>• `LogoutServlet`: Clears and invalidates session. |

---

## 🔐 Pre-loaded Credentials for Demo

Use any of these accounts in the Login Modal:

| Username | Password | Role | Full Name | Department |
|---|---|---|---|---|
| `admin` | `Admin@2026` | Athletics Director (ADMIN) | Prof. Rajesh Kumar | Physical Education |
| `coach_vikram` | `Vikram@123` | Head Football Coach (COACH) | Vikram Rathore | Sports Department |
| `sidharth38` | `Sidharth@2026` | Varsity Captain (ATHLETE) | Sidharth P | MCA |

*You can also click **"Register"** in the web modal to create a new user account on the fly!*

---

## 🏅 Preloaded Varsity Sports & Roster Data

The system is preloaded with **6 sports disciplines, 30+ detailed athlete profiles, 6 varsity teams, and scheduled tournament fixtures**:

1. **Football (Varsity FC)**
   - Coach: *Vikram Rathore* | Captain: *Sidharth P (#10, Striker)*
   - Players: Arjun Nair (#7, Winger), Rahul Verma (#4, Defender), Farhan Qureshi (#1, Goalkeeper), Rohan Joshi (#8, Midfielder).
2. **Cricket (Campus Kings XI)**
   - Coach: *Sunil Gavaskar K* | Captain: *Aditya Sharma (#18, Top-order Batsman)*
   - Players: Jasprit Patel (#93, Fast Bowler), Ravindra Singh (#8, All-Rounder), Rishabh Pantul (#17, Wicketkeeper), Shubman Gillani (#77, Batsman).
3. **Basketball (Campus Titans)**
   - Coach: *David Miller* | Captain: *Karan Oberoi (#23, Small Forward)*
   - Players: Neil Armstrong (#30, Point Guard), Jason Roy (#15, Center), Varun Dhawan (#11, Shooting Guard), Harpreet Singh (#34, Power Forward).
4. **Badminton (Shuttle Smashers)**
   - Coach: *P. Gopichand V* | Captain: *Ananya Sen (#1, Singles Specialist)*
   - Players: Lakshya Das (#2, Singles), Satwik Reddy (#7, Doubles), Chirag Shetty (#9, Doubles), Malvika Bansod (#4, Singles).
5. **Volleyball (Spikers United)**
   - Coach: *K. J. George* | Captain: *Naveen Kumar (#5, Setter)*
   - Players: Akhil Raj (#9, Outside Hitter), Jerome Vinith (#12, Opposite Hitter), Amit Gulia (#7, Middle Blocker), Mohan Ukkrapandian (#2, Libero).
6. **Athletics & Track (Campus Track Stars)**
   - Coach: *P. T. Usha M* | Captain: *Neeraj Chopra K (#1, Javelin Throw)*
   - Players: Hima Das S (#4, 400m Sprint), Avinash Sable (#3, 3000m Steeplechase), Tejaswin Shankar (#5, High Jump), Jyothi Yarraji (#10, 100m Hurdles).

---

## 📂 Project Directory Structure

```
Campus_Sports_Management/
│
├── campus_sports_app.html          <-- Standalone web app (double-click to view instantly)
├── run_project.bat                 <-- One-click batch runner for Windows
├── README.md                       <-- Academic project documentation
│
├── .vscode/
│   ├── tasks.json                  <-- VS Code compilation & test tasks
│   └── launch.json                 <-- VS Code debugger configurations
│
├── src/
│   └── com/
│       └── campus/
│           └── sports/
│               ├── Main.java                        <-- Entry point & academic CLI runner
│               ├── model/
│               │   ├── User.java                    <-- Phase 1: User entity + String validations
│               │   ├── Player.java                  <-- Athlete profile entity
│               │   ├── SportTeam.java               <-- Team roster & coach entity
│               │   └── MatchFixture.java            <-- Fixtures & tournaments entity
│               ├── service/
│               │   ├── UserService.java             <-- Phase 2: Interface
│               │   ├── UserServiceImpl.java         <-- Phase 2: Service implementation
│               │   ├── SportsService.java           <-- Phase 2: Interface
│               │   └── SportsServiceImpl.java       <-- Phase 2: 30+ Athletes & JSON exporter
│               ├── exception/
│               │   ├── ValidationException.java     <-- Custom checked exception
│               │   ├── InvalidCredentialsException.java
│               │   └── UserAlreadyExistsException.java
│               ├── controller/
│               │   ├── AuthServlet.java             <-- Phase 4: Authentication servlet
│               │   ├── DashboardServlet.java        <-- Phase 4: Protected dashboard servlet
│               │   └── LogoutServlet.java           <-- Phase 4: Session invalidation servlet
│               └── server/
│                   ├── HttpSessionManager.java      <-- Phase 4: Full HttpSession implementation
│                   └── SportsAppServer.java         <-- Embedded HTTP server on port 8080
│
├── web/
│   └── index.html                  <-- Full responsive UI (HTML5, CSS3, ES6 JS)
│
└── bin/                            <-- Compiled .class bytecode
```

---

## 💡 How to Demonstrate to the Teacher (Quick Script)

1. **Start the Demonstration:**
   - Double-click `run_project.bat` and press **`2`**.
   - Show the terminal output: All 4 phases print green `[PASS]` marks testing validations, custom exceptions, JSON output, and session creation/invalidation.
2. **Demonstrate the Web Application:**
   - Run option **`1`** (or open `http://localhost:8080`).
   - Show the sports categories (Football, Cricket, Basketball, Badminton, Volleyball, Athletics).
   - Click on any athlete card to open the **Athlete Dossier Modal** showing jersey number, position, fitness score, blood group, matches, goals/points/wickets, and achievements.
   - Use the **Search bar** to search for any player by name or position.
   - Use the **Sport filter tabs** to switch between games.
3. **Demonstrate Authentication & Protected Session (Phase 4):**
   - Click on the **"Officials & Roster"** tab without logging in.
   - Point out that roster modifications are restricted (`SESSION STATUS: GUEST MODE`).
   - Click **"Sign In to Coach & Official Portal"**.
   - Enter `admin` / `Admin@2026`.
   - The session updates to `VERIFIED VARSITY SESSION ACTIVE` with an assigned `JSESSIONID`.
   - The **"Register New Athlete"** form unlocks! Add a new athlete to show live update.
   - Click **"Sign Out"** to demonstrate session invalidation and reversion to guest mode.
4. **Demonstrate JSON Data Feed (Phase 3):**
   - Click on the **"JSON Data Feed"** tab.
   - Show the structured JSON format generated by Java backend service.
   - Click **"Download JSON File"** to download the university roster payload.

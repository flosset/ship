# Christopher Columbus Adventure - Requirements

## Overview
This project extends the Assignment 2 Christopher Columbus Adventure game into a client-server web application. The game runs on a Java backend using NanoHTTPD and a React + TypeScript web frontend. The player controls Christopher Columbus's ship across a 20x20 ocean grid to find the hidden treasure while avoiding pirate ships and sea monsters.

## Functional Requirements
- **Ocean Grid:** Generate a 20x20 ocean grid with 45 randomly placed islands that block movement.
- **Player Movement:** Allow the user to move Columbus's ship north, south, east, or west using keyboard controls (Arrow keys or WASD) or on-screen buttons. The ship cannot move onto islands or outside the grid.
- **Treasure and Win Condition:** Place a treasure on a reachable water cell. If Columbus reaches the treasure before being caught, end the game and display a win message.
- **Pirate Ships and AI Strategies:** Spawn three pirate ships that react whenever Columbus moves. Each pirate uses a different movement strategy:
  - *BFS Chase:* Finds the shortest path around islands to chase Columbus directly.
  - *Intercept:* Aims a few cells ahead of Columbus's current heading to cut him off, switching to direct chase when close.
  - *Patrol and Guard:* Patrols around the treasure while Columbus is far away, then chases once he gets within range.
- **Sea Monsters:** Spawn sea monsters organized into groups (pods) that swim within bounded ocean zones each turn.
- **Loss Condition:** End the game and display a loss message if a pirate ship or sea monster catches Columbus (or if Columbus sails into one).
- **Whirlpools (Extension):** Place two whirlpool pairs on open water cells. Sailing into a whirlpool entry teleports Columbus to its linked exit cell and notifies the player.
- **Game Reset:** Allow the player to start a new game at any time, resetting the ocean map, treasure, pirates, sea monsters, and whirlpools.
- **Client-Server Communication:** Expose HTTP endpoints (`/state`, `/move?dir=...`, `/newgame`) on the Java server that return the updated game state as JSON to the React client.

## Non-Functional Requirements
- **Separation of Concerns:** Keep all game logic and state management on the Java backend; the React frontend only handles rendering and user input.
- **Responsiveness:** Game moves and board updates should feel immediate over localhost without reloading the page.
- **Maintainability:** Organize backend classes into packages by responsibility (`strategy`, `factory`, `composite`) and frontend code into `types`, `api`, `hooks`, and `components`.
- **Reliability:** Guarantee that the treasure is placed on a reachable water cell so every generated map is winnable, and validate invalid HTTP routes/parameters with proper status codes (`400`, `404`).
- **Testability:** Core backend logic must be decoupled from the HTTP and UI layers so it can be verified with JUnit 5 unit tests.

## Constraints
- Backend must be written in Java using Maven and NanoHTTPD (running on `http://localhost:8080`).
- Frontend must be a web application built with React and TypeScript (running via Vite and proxying API requests to port `8080`).
- Implementation must use at least five software design patterns:
  1. **Observer** (`Ship` notifies `PirateShip` observers on movement)
  2. **Singleton** (`OceanMap.getInstance()` ensures a single shared map)
  3. **Strategy** (`PirateMovementStrategy` implementations for pirate AI)
  4. **Factory Method** (`PirateShipFactory` subclasses create each pirate type)
  5. **Composite** (`SeaMonsterComponent`, `SeaMonster`, and `MonsterPod` manage monsters hierarchically)
- At least two classes must have JUnit 5 unit tests (`OceanMapTest` and `PirateShipTest`).

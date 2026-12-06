# Christopher Columbus Adventure - Requirements

## Overview
This extends my Lab 2 Christopher Columbus Adventure game into a client-server web app, using Java + NanoHTTPD for the backend and React + TypeScript for the frontend.

## Functional Requirements
- **Grid:** 20x20 ocean map with 45 random islands that block movement.
- **Controls:** Move Columbus north, south, east, or west with WASD or arrow keys. Can't move onto islands or off the map.
- **Treasure & Winning:** One treasure spawns on a reachable water tile. If Columbus gets to it first, you win and a win message shows up.
- **Pirates:** 3 pirate ships spawn and move each time Columbus moves, using 3 different strategies:
  - *Chaser*: uses BFS to take the shortest path straight to Columbus.
  - *Ambush*: tries to cut Columbus off a few tiles ahead of where he's going, then chases directly when close.
  - *Guard*: patrols around the treasure and chases if Columbus gets nearby.
- **Sea Monsters:** Swim around their own areas of the map each turn, grouped into pods.
- **Losing:** Running into a pirate or sea monster (or getting caught by one) ends the game with a loss message.
- **Whirlpools (Extension):** 2 pairs of whirlpools teleport Columbus from the entry tile to the exit tile.
- **Reset:** New Game / Play Again button starts a fresh game with a new map and spawns.
- **Client-Server API:** Frontend calls `/state`, `/move?dir=...`, and `/newgame` on the Java server and gets back JSON.

## Non-Functional Requirements
- **Separation of Concerns:** Game logic stays in Java; React just displays the board and sends key presses.
- **Responsiveness:** Moves update right away on localhost with no page reload, and inputs lock briefly until the move response comes back.
- **Reliability:** Uses BFS to make sure the treasure is always reachable, and returns `400`/`404` for bad requests.
- **Organization:** Code is split into packages (`strategy`, `factory`, `composite` on the backend; `api`, `hooks`, `components`, `types` on the frontend) so it's easier to maintain and test.

## Constraints
- **Backend:** Java, Maven, NanoHTTPD on port `8080`.
- **Frontend:** React, TypeScript, and Vite proxying requests to `localhost:8080`.
- **Design Patterns (5):**
  1. **Observer** (`Ship` notifies `PirateShip`)
  2. **Singleton** (`OceanMap.getInstance()`)
  3. **Strategy** (`PirateMovementStrategy` with BFS chase, ambush, and guard)
  4. **Factory Method** (`PirateShipFactory` subclasses for each pirate type)
  5. **Composite** (`SeaMonsterComponent`, `SeaMonster`, `MonsterPod`)
- **Testing:** JUnit 5 tests for two classes (`OceanMapTest` and `PirateShipTest`).

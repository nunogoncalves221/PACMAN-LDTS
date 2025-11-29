# Documentation

## 1. Problems Related to the Use of Design Patterns

### MVC (Model–View–Controller)
The game required a clear separation between the data representing the game world  
(player, ghosts, walls), the logic that updates that data, and the rendering  
responsible for displaying that world in the terminal. Without such separation,  
these responsibilities risk becoming interdependent, which reduces clarity and  
complicates future extensions.

---

### 1.2 State Pattern
The game needed to support different phases (gameplay, menus, game over, etc.)  
and each phase requires distinct behaviour. Handling all phases with one  
continuous control loop would make the system rigid and difficult to extend.

---

### 1.3 Factory Method
Ghosts are entities that may later have different types or behaviours.  
Creating them directly where they are needed would spread construction logic  
across the codebase, making modification or extension inconvenient.


---

## 2. Design Patterns Used and Their Consequences

### 2.1 MVC (Model–View–Controller)
The project adopts a clear separation between:
- **Model** – game state
- **View** – rendering through the GUI abstraction
- **Controller** – input handling and state updates

**Consequences:**
- High modularity
- Clear separation of responsibilities
- Rendering can be changed without affecting game logic
- Views and controllers can be unit tested independently

---

### 2.2 State Pattern
The game loop is structured using a `GameState` interface.  
Currently, only `PlayingState` exists, but the system is prepared for  
`MenuState`, `PauseState`, and `GameOverState`.

**Consequences:**
- New states can be added with minimal changes
- Game behaviour is organised and easy to extend
- Game loop logic is separated from game-specific behaviour

---

### 2.3 Factory Method
`GhostFactory` abstracts the creation of ghosts.

**Consequences:**
- Adding new ghost types requires no changes in the Model
- Object creation is centralised and easier to modify

---

## 3. UML Diagram (High-Level Architecture)

```plantuml
@startuml

title High-Level Architecture Overview

interface GUI
class LanternaGUI

GUI <|-- LanternaGUI

class Model {
  Player player
  List<Ghost> ghosts
  List<StaticEntity> walls
}

class Player
class Ghost
class StaticEntity
class Wall

class PlayingViewer
class PlayerViewer
class GhostViewer
class WallViewer

class GameController
interface GameState
class PlayingState

class PlayerController
class CollisionController
class GhostFactory

Model --> Player
Model --> Ghost
Model --> StaticEntity

PlayingState --> PlayerController
PlayingState --> CollisionController
PlayingState --> PlayingViewer

PlayingViewer --> PlayerViewer
PlayingViewer --> GhostViewer
PlayingViewer --> WallViewer

GameController --> PlayingState

GhostFactory --> Ghost

@enduml

# Pacman

## Description
This is a **Pacman-inspired game** implemented in Java using the **Lanterna** library.  
The player controls **Pacman (`O`)** through a grid of walls and tries to avoid **ghosts (`G`)** while navigating the maze.

---

## Already Implemented Features
## Implemented Features
- Player movement using arrow keys
- Rendering of player, walls, and ghosts in the terminal
- Collision with walls (player cannot walk through them)
- Collision with ghosts (player cannot walk through them)
- Escape key closes the game
- Continuous frame-based rendering with Lanterna


---

## Planned Features
- Menus (**start**, **pause**, **game over**)
- Multiple ghost behaviors (**chase**, **random**, **patrol**)
- Collectible dots and/or items in the maze
- Score system
- Power-ups (**eat ghosts temporarily**)
- Custom levels


---

## Mockups
Below are early mockups representing the initial layout of the terminal interface and game grid.  
These mockups were used to plan the placement of the player, ghosts, and walls before implementing the rendering logic.

<p align="center" justify="center">
  <img src="docs/mockups/mockup_entities.jpeg" width="60%"/>
</p>

<p align="center" justify="center">
  <img src="docs/mockups/mockup_interactions.jpeg" width="60%"/>
</p>

<p align="center" justify="center">
  <img src="docs/mockups/mockup_menu.jpeg" width="60%"/>
</p>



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

## 3. UML Diagrams

### 3.1 States UML
<p align="center" justify="center">
  <img src="docs/uml/states_uml.png" width="60%"/>
</p>

---

### 3.2 Model UML
<p align="center" justify="center">
  <img src="docs/uml/model_uml.png" width="60%"/>
</p>

---

### 3.3 Viewer UML
<p align="center" justify="center">
  <img src="docs/uml/viewer_uml.png" width="60%"/>
</p>

---

### 3.4 Controller UML
<p align="center" justify="center">
  <img src="docs/uml/controller_uml.png" width="30%"/>
</p>

---

### 3.5 GUI UML
<p align="center" justify="center">
  <img src="docs/uml/controller_uml.png" width="30%"/>
</p>
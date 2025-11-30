# Pacman

## Description
This is a **Pacman-inspired game** implemented in Java using the **Lanterna** library.  
The player controls **Pacman (`O`)** through a grid of walls and tries to avoid **ghosts (`G`)** while navigating the maze.  
This project is being developed for L.EIC014 - LDTS by:
- João Amaro up202403344
- José Costa up202403346
- Nuno Gonçalves up202403355
---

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

### 1.1 MVC (Model–View–Controller)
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

### 1.4 Observer Pattern (potential future use)
As the game expands, some components such as the score system will need to  
react automatically to changes in the Model. This is important because  
these components are updated very frequently in a game like this.  

---

### 1.5 Strategy Pattern (potential future use)
Ghost behaviour may become more complex and varied. Coding every possible  
movement pattern inside the Ghost class would quickly make the logic rigid and  
difficult to maintain.  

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
The systemn supports multiple states: `PlayingState`, `MenuState`,  
`PauseState`, and `GameOverState`, each implementing its own behaviour, allowing the creations of Menus, for example.

**Consequences:**
- New states can still be added with minimal changes
- Existing states are cleanly separated and easy to maintain
- Game behaviour is modular and organised
- Game loop logic remains independent of each state’s specific behaviour

---

### 2.3 Factory Method
`GhostFactory`, `PelletFactory` and `PowerPelletFactory` abstract the creation of some elements.

**Consequences:**
- Adding new ghost types requires no changes in the Model
- Object creation is centralised and easier to modify
- Game entities can be instantiated with different configurations without changing gameplay logic

---

### 2.4 Observer Pattern (planned but not yet implemented)
Introducing the Observer pattern would allow the game's systems to communicate  
through lightweight notifications rather than direct references. This enables  
features such as score tracking.  

**Consequences if adopted:**
- Components interact through events instead of direct method calls
- Additional listeners can be introduced without modifying existing code
- The game's logic becomes more modular and easier to evolve
- Behaviour triggered by gameplay events becomes simpler to coordinate (collecting pellets, for example)

---

### 2.5 Strategy Pattern (planned but not yet implemented)
Using the Strategy pattern for ghost behaviour makes it possible to encapsulate  
movement rules in independent strategy classes. Each ghost can select or switch  
between strategies depending on the game state or its own internal rules.  

**Consequences if adopted:**
- Behavioural logic is kept separate from the entities that use it
- Different ghosts can share or reuse movement algorithms
- New movement styles can be plugged in without altering core gameplay code
- Behaviour changes become explicit and straightforward to manage

---

## 3. UML Diagrams

#### Important to mention that these may not represent the final product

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
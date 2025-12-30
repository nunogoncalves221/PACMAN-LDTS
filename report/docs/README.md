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
- Collision with walls (player and ghosts cannot walk through them)
- Collision with ghosts (life loss or ghost eaten depending on player state)
- Tunnel mechanics (wrapping movement across the map edges)
- Menus (**start**, **pause**, **game over**)
- Menu navigation using keyboard input
- Multiple ghost behaviors (**chase**, **random**, **patrol**)
- Collectible dots in the maze
- Score system
- Life system (player has limited lives)
- Power-ups (**eat ghosts temporarily**)
- Player state system (**normal**, **powered**)

---

## Planned Features
- All planned core features were successfully implemented (with the exception of multiple levels).

---


# Design

## 1. Problems Related to the Use of Design Patterns

### 1.1 MVC (Model–View–Controller)
The game required a clear separation between the data representing the game world  
(player, ghosts, walls, score, lives), the logic that updates that data, and the  
rendering responsible for displaying that world in the terminal. Without such  
separation, these responsibilities risk becoming interdependent, which reduces  
clarity and complicates future extensions.

--- 

### 1.2 State Pattern
The game needed to support different phases (gameplay, menus, pause, game over,  
etc.), and each phase requires distinct behaviour. Handling all phases with one  
continuous control loop would make the system rigid and difficult to extend.

---

### 1.3 Strategy Pattern
Ghost behaviour varies depending on the intended movement logic (chase, random,  
or patrol). Coding every possible movement pattern directly inside the Ghost class  
would make the logic rigid and difficult to maintain, limiting extensibility.

---

## 2. Design Patterns Used and Their Consequences

### 2.1 MVC (Model–View–Controller)
The project adopts a clear separation between:
- **Model** – game state and core logic
- **View** – rendering through the GUI abstraction
- **Controller** – input handling and state updates

**Consequences:**
- High modularity
- Clear separation of responsibilities
- Rendering can be changed without affecting game logic
- Models and controllers can be unit tested independently

---

### 2.2 State Pattern
The game loop is structured using a `GameState` abstraction.  
The system supports multiple states such as `PlayingState`, `MenuState`,  
`PauseState`, and `GameOverState`, each implementing its own behaviour and allowing  
the creation of distinct menus and game phases.

**Consequences:**
- New states can be added with minimal changes
- Existing states are cleanly separated and easy to maintain
- Game behaviour is modular and organised
- Game loop logic remains independent of each state’s specific behaviour

---

### 2.3 Strategy Pattern
The Strategy pattern is used to encapsulate ghost movement behaviour. Each ghost  
uses an independent strategy that defines how its next position is chosen, such  
as chasing the player, moving randomly, or following a patrol route.

**Consequences:**
- Behavioural logic is kept separate from the entities that use it
- Different ghosts can share or reuse movement algorithms
- New movement styles can be added without altering core gameplay code
- Behaviour changes are explicit and straightforward to manage

---

## 3. UML Diagrams

### 3.1 States UML
<p align="center" justify="center">
  <img src="uml/states_uml.png" width="60%"/>
</p>

---

### 3.2 Model UML
<p align="center" justify="center">
  <img src="uml/model_uml.png" width="60%"/>
</p>

---

### 3.3 Viewer UML
<p align="center" justify="center">
  <img src="uml/viewer_uml.png" width="60%"/>
</p>

---

### 3.4 Controller UML
<p align="center" justify="center">
  <img src="uml/controller_uml.png" width="30%"/>
</p>

---

### 3.5 GUI UML
<p align="center" justify="center">
  <img src="uml/controller_uml.png" width="30%"/>
</p>

---

## Mockups
Below are early mockups representing the initial layout of the terminal interface and game grid.  
These mockups were used to plan the placement of the player, ghosts, and walls before implementing the rendering logic.

<p align="center" justify="center">
  <img src="mockups/mockup_entities.jpeg" width="60%"/>
</p>

<p align="center" justify="center">
  <img src="mockups/mockup_interactions.jpeg" width="60%"/>
</p>

<p align="center" justify="center">
  <img src="mockups/mockup_menu.jpeg" width="60%"/>
</p>

---

## Known-code smells

We have fixed all the errors reported by error-prone. No other major code smells identified.

## Testing

### Screenshot of coverage report
<p align="center" justify="center">
  <img src="images/screenshots/codecoverage.png"/>
</p>
<p align="center">
  <b><i>Code coverage screenshot</i></b>
</p>

### Link to mutation testing report
[Mutation tests](../pitest/index.html)

### Screenshot of mutation testing report
<p align="center" justify="center">
  <img src="images/screenshots/testingreport.png"/>
</p>
<p align="center">
  <b><i>Mutation testing report screenshot</i></b>
</p>

## Self-evaluation

The work was divided in a mutual way and we all contributed with our best. It helped us to enrich our java and principle/pattern knwoledge, as well as our team work.

- João Amaro: 33.3%
- José Costa: 33.3%
- Nuno Gonçalves: 33.3%
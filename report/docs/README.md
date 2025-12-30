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
The planned features are speculative in nature and serve mainly to illustrate possible future improvements rather than concrete development commitments.
- High score saving (some kind of system to keep track of the high scores of the user)
- Settings menu (to adjust sound and/or difficulty)

---


## Design

### OVERALL ARCHITECTURE: MVC AND GAME LOOP
**Problem in Context**

Without architectural separation, rendering, input handling, and game logic
would become tightly coupled, making testing and future changes difficult.

**The Pattern**

The project follows the MVC architectural pattern, combined with a
central game loop that updates the current game state.

**Implementation**

- model – game entities and state
- view – terminal rendering using lanterna
- controller – input processing and state updates

The game loop repeatedly processes input, updates logic, and renders output.

**Consequences**

Benefits:

- high modularity and testability
- clear separation of responsibilities
- rendering can change independently of logic

Liabilities:

- higher initial complexity

### GHOSTS SHOULD HAVE DIFFERENT MOVEMENT BEHAVIOURS
**Problem in Context**

Initially, ghost movement logic tended to accumulate inside a single controller,
with multiple conditional branches deciding how each ghost should move. This
approach quickly became difficult to extend, especially when introducing new
ghost behaviours or modifying existing ones. It also violated the
Open/Closed Principle, as adding new behaviours required modifying existing
code.

**The Pattern**

We applied the Strategy Pattern to encapsulate ghost movement behaviour.
Each ghost is associated with a GhostMovementStrategy that determines how its
next position is chosen. This allows movement algorithms to vary independently
from the ghost entity itself.

**Implementation**

Each movement behaviour is implemented as a class that implements the
GhostMovementStrategy interface. Examples include:

- FollowStrategy
- RandomStrategy
- ForwardBiasStrategy
- CowardStrategy
- FleeStrategy

The Ghost class holds a reference to its current strategy, which can be
changed dynamically (e.g., when the player is powered).

**Consequences**

Benefits:
- ghost behaviour is modular and reusable
- new movement patterns can be added without modifying existing ghosts
- runtime behaviour changes are explicit and controlled

Liabilities:
- increased number of classes
- harder to trace movement logic during debugging

### THE PLAYER SHOULD BEHAVE DIFFERENTLY WHEN POWERED
**Problem in Context**

When the player collects a power pellet, several aspects of gameplay change:
ghost collisions, visual feedback, etc. Handling this with flags
and conditionals scattered across controllers would reduce clarity and increase
coupling.

**The Pattern**

We used the State Pattern to model player behaviour. Each player state
represents a distinct mode of interaction with the game world.

**Implementation**

The Player class maintains a reference to a PlayerState. Concrete states,
such as PoweredState, define specific behaviour and duration logic.
State transitions occur explicitly when power pellets are collected or expire.

**Consequences**

Benefits:
- player behaviour is clearly separated by state
- avoids complex conditional logic
- new player states can be added easily

Liabilities:
- additional abstraction increases conceptual complexity
- requires careful management of state transitions

### THE GAME SHOULD SUPPORT MULTIPLE SCREENS AND PHASES
**Problem in Context**

The game includes menus, gameplay, pause, and game over screens, each with
distinct logic and input handling. Managing all phases inside a single loop
would lead to rigid and error-prone code.

**The Pattern**

We applied the State Pattern to model game phases. Each game state implements
its own update and rendering logic.

**Implementation**

The main game loop delegates execution to the active GameState, such as
MenuState, PlayingState, or GameOverState. Transitions occur explicitly
based on player input or game events.

**Consequences**

Benefits:
- clean separation between game phases
- easy to add or modify states
- improved readability and maintainability

Liabilities:
- increased number of classes

---

### Known Code Smells

#### 1 - Duplication of Logic

Similar logic exists in different parts of the codebase, such as collision checks for different entity types or tunnel handling for players and ghosts.

**Why it is a smell:**
Duplicated code increases maintenance effort and the risk of inconsistent behaviour when changes are made.

**Why it was tolerated:**
The duplicated logic is minimal and explicit, improving readability and avoiding premature abstraction that could complicate the design.

#### 2 - God Class (PlayingController)

The PlayingController class concentrates a large number of responsibilities, including input handling, pause management, life management, collision handling, tunnel logic, ghost strategy updates, sound triggering, level progression, and overall game flow control.

**Why it is a smell:**
This clearly violates the Single Responsibility Principle. The class is large, complex, and difficult to fully understand without reading it end-to-end. Any change to gameplay logic risks affecting unrelated functionality.

**Why it was tolerated:**
As the central controller, PlayingController acts as the orchestration point of the game loop. Centralising this logic simplified reasoning about game flow and avoided excessive indirection between multiple small controllers.

#### 3 - Hardcoded Gameplay Constants

Throughout the project, several numeric values are embedded directly in the code to control gameplay aspects such as timing, durations, delays, and scoring (for example, durations of temporary effects, pause times, or fixed limits).

**Why it is a smell:**
Embedding literal values directly in the code reduces readability and expressiveness, as the semantic meaning of those values is not immediately obvious. It also makes future adjustments more error-prone, since changing a gameplay parameter may require searching for multiple occurrences of the same value.

**Why it was tolerated:**
These constants are few, stable, and tightly coupled to the intended game mechanics. Given the limited scope of the project, introducing configuration files or additional constant classes would increase complexity without providing significant practical benefits.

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
__1. Project Objective__  
This project consists of developing a game called Nibbles. The goal is to move a snake on
a board to eat food, which makes it grow and increases the score, while avoiding hitting
the walls or its own body.
    
__2. Movement and Position Management__   
The Direction and Position classes were designed first, as they form the foundation for
all movement on the board. The Direction class represents a movement (left, right, up,
down). The Position class represents a cell on the board and allows for the calculation
of a new position based on a given direction. This choice greatly simplifies the snake’s
movement logic and the generation of walls.

__3. Modeling Board Objects__  
The abstract class BoardObject was then introduced because several objects shared simi-
lar behaviors, such as color and position. The Wall, Snake, and Food classes inherit from
this class. A wall is modeled as a set of consecutive positions, while food occupies a single
position.

__4. Snake Modeling__  
The snake’s body is represented by a list of positions to allow for efficient movement.
Movement consists of adding a new head and removing the tail, except when the snake
grows (when it eats food). A life state is associated with the snake to manage the end of
the game.

__5. The Game Board__  
The Board class centralizes the game state. It contains the board dimensions, the walls,
the single snake, and the food. It provides methods to verify if a position is valid and
unoccupied.

__6. Random Generation and Collisions__  
The RandomPosition class allows for the generation of free random positions on the
board. It is used during initialization to place internal walls, the snake, and the food.
Specific collision rules, such as collisions between the snake and itself or with the walls,
are grouped within the Collision class.

__7. Game Initialization__  
The BoardInitialization class is responsible for the complete creation of a game ses-
sion. It builds a new board, places the boundary walls, generates random internal walls,
positions the snake in a valid manner, and places the food. All generations are performed
under constraints to guarantee that the game is playable as soon as it starts.

__8. Game Loop__   
The game logic is centralized in the Game class. At each step of the game, the update
method is called to evolve the snake’s state, handle collisions, and update the score and
level.

__9. Animation__  
Animation and user interactions are handled by the NibblesFrame class. This class
initializes a new game, regularly triggers game updates, and refreshes the board display.
It also manages keyboard input to control the snake’s direction (arrow keys), as well as
pausing and resuming the game (space bar). The animation speed is adjusted during level
changes.

__10. Score Management__  
A scoring system was added to count the number of fruits consumed by the snake. This
functionality is implemented in the ScorePoints class, which simply maintains a counter
of eaten fruits. With every collision between the snake and food, the counter is incre-
mented. The score is displayed in real-time in the window title, allowing the player to
track their progress.
11
Level Management
Game progression is managed by the Level class. A level corresponds to a fixed number
of fruits to be consumed. When this threshold is reached, the level is incremented, and the
score is reset for the following level. With each level change, the game speed is increased
by reducing the animation delay, making the game progressively more difficult

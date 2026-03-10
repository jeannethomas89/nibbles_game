public class Game {

    private Board board;
    private Snake snake;
    private Collision collision;
    private boolean gameOver;
    private ScorePoints score;
    private Level level;

    public Game(Board boardGame) {
        board = boardGame;
        snake = board.getSnake();
        collision = new Collision();
        gameOver = false;
        score = new ScorePoints();
        level = new Level(5); // 5 fruits par niveau
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public int getScore() {
        return score.getFruitsEaten();
    }

    public void update() {
        if (gameOver) {
            return;
        }

        snake.move();
        
        //collision with food
        if (board.getFood() != null && collision.snakeVsFood(snake, board.getFood())) {
            snake.grow(5);
            score.fruitEaten();
            if (level.shouldChangeLevel(score.getFruitsEaten())) {
                level.nextLevel();
                snake.resetSize(5); 
                score.reset();
                board.setFood(new Food(board.getFood().getColor(), RandomPosition.randomFreePosition(board)));
                return;
            }
            board.setFood(new Food(board.getFood().getColor(), RandomPosition.randomFreePosition(board)));

        }

        // collision with board,wall or snake
        if (collision.snakeVsWall(snake, board) || collision.snakeVsSnake(snake, board) || !board.isInside(snake.getHead())) {
            snake.die();
            gameOver = true;
            return;
        }
    }
    
    public int getCurrentLevel() {
        return level.getCurrentLevel(); 
    }

}

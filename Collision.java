public class Collision {

	public boolean snakeVsFood(Snake snake, Food food) {
        return snake.getHead().getRow() == food.getPosition().getRow() && snake.getHead().getCol() == food.getPosition().getCol();
    }
	
    public boolean snakeVsWall(Snake snake, Board board) {
        for (Wall wall : board.getWalls()) {
            if (Position.containsPosition(wall.getPositions(), snake.getHead())) {
                return true;
            }
        }
        return false;
    }

    public boolean snakeVsSnake(Snake snake, Board board) {
    	return Position.containsPosition(snake.getBody().subList(1, snake.getBody().size()), snake.getHead());
    }    
}

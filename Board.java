import java.util.ArrayList;

public class Board {

    private int rows;
    private int cols;
    private Food food;
    private ArrayList<Wall> walls;
    private Snake snake;   
    private BoardPanel panel;

    //bpardpanel
    public Board(int rowsBoard, int colsBoard, BoardPanel panelBoard) {
        rows = rowsBoard;
        cols = colsBoard;
        panel = panelBoard;
        walls = new ArrayList<Wall>();
    }

    public int getRows() {
        return rows;
    }

    public int getCols() {
        return cols;
    }

    public Food getFood() {
        return food;
    }
    
    public ArrayList<Wall> getWalls() {
        return walls;
    }
    
    public Snake getSnake() {
        return snake;
    }
    
    public BoardPanel getPanel() {
    	return panel;
    }
    
    public void setSnake(Snake snakeBoard) {
    	snake = snakeBoard;
    }
    
    public void setFood(Food foodBoard) {
        food = foodBoard;
    }

    public void addWall(Wall w) {
        walls.add(w);
    }


    public boolean isInside(Position position) {
        return position.getRow() >= 0 && position.getRow() < rows && position.getCol() >= 0 && position.getCol() < cols;
    }

    public boolean isFree(Position position) {
        if (isInside(position)==false) {
        	return false;
        }

        for (Wall wall : walls) {
            if (wall != null && Position.containsPosition(wall.getPositions(), position)) {
                return false;
            }
        }
        
        if (snake != null && snake.occupies(position)) {
        	return false;
        }
        return true;        
    }
    
    public void clear() {
        walls.clear();
        food = null;
        snake = null;
    }

    public void draw() {
        panel.clear();

        if (food != null) {
            food.draw(panel);
        }

        for (Wall wall : walls) {
            wall.draw(panel);
        }


        if (snake != null && snake.isAlive() ) {
        	snake.draw(panel);
        }
       
        panel.repaint();
    }
}

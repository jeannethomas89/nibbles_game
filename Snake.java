import java.awt.Color;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Snake extends BoardObjects {

    private LinkedList<Position> body;
    private Direction direction;
    private boolean alive;
    private int counterGrowth;

    public Snake(Color color, LinkedList<Position> bodySnake, Direction directionSnake) {
        super(color);
        body = bodySnake;
        direction = directionSnake;
        alive = true;
        counterGrowth = 0;
    }

    public Position getHead() {
        return body.getFirst();
    }

    public LinkedList<Position> getBody(){
    	return body;
    }
    
    public Direction getDirection() {
    	return direction;
    }
    public void setDirection(Direction directionSnake) {
        direction = directionSnake;
    }

    public boolean isAlive() {
        return alive;
    }
    
    public void die() {
        alive = false;
    }

    public void grow(int amount) {
        counterGrowth += amount;
    }
    
    // first did with == but compared the memory and not the object itself
    public boolean occupies(Position position) {
        return Position.containsPosition(body, position);
    }

    //this method allow the snake to move, by moving the head and 
    //in one case : delete the queue
    //in another case (if the snake grows) : just subtract 1 to the counter "counterGrowth"
    public void move() {
        if (!alive){
        	return;
        }

        Position newHead = getHead().changePosition(direction);
        body.addFirst(newHead);
        
        if (counterGrowth > 0) {
        	counterGrowth--;
        } 
        else {
            body.removeLast();
        }
    }

    public void resetSize(int initialSize) {
        //while the snake is bigger than the first size, we substract the queue
        while (body.size() > initialSize) {
            body.removeLast();
        }
    }

    @Override
    public void draw(BoardPanel panel) {
    	if (body.isEmpty()) {
    		return;
    	}
    	//use containers, iterator
    	panel.drawOval(getHead().getRow(), getHead().getCol(), color, 100);
        for(int i=1; i < body.size(); i++) {
        	panel.drawRectangle(body.get(i).getRow(), body.get(i).getCol(), color, 100);        	
        }
    }  
}
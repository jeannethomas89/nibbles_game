import java.awt.Color;
import java.util.LinkedList;

public class BoardInitialization {

    public Board createGame(int rows, int cols, BoardPanel panel) {
        Board board = new Board(rows, cols, panel);
        placeBorderWalls(board);
        placeInternalWalls(board);
        placeSnake(board);
        placeFood(board);
        
        return board;
    }

    private void placeBorderWalls(Board board) {
        int rows = board.getRows();
        int cols = board.getCols();

        // murs horizontaux
        board.addWall(new Wall(Color.gray,new Position(0, 0), cols, Direction.right));
        board.addWall(new Wall(Color.gray,new Position(rows - 1, 0), cols, Direction.right));

        // murs verticaux
        board.addWall(new Wall(Color.gray, new Position(0, 0), rows, Direction.down));
        board.addWall(new Wall(Color.gray,new Position(0, cols - 1), rows, Direction.down));
    }
    
    private void placeInternalWalls(Board board) {
        int minWalls = 1;
        int maxWalls = 4;

        int numberOfWalls = minWalls + (int)(Math.random() * (maxWalls - minWalls + 1));

        for (int i = 0; i < numberOfWalls; i++) {
            boolean placed = false;
            //do a finite number of try
            while (!placed) {
            	Direction dir;
            	if (Math.random() < 0.5) {
            	    dir = Direction.right;
            	} else {
            	    dir = Direction.down;
            	}

                int length = 3 + (int)(Math.random() * 6);
                Position start = RandomPosition.randomFreePosition(board);
                
                if (start == null) {
                    return;
                }

                Wall wall = new Wall(Color.GRAY, start, length, dir);

                boolean valid = true;
                for (Position p : wall.getPositions()) {
                    if (!board.isInside(p) || !board.isFree(p)) {
                        valid = false;
                        break;
                    }  
                }
                if (valid) {
                    board.addWall(wall);
                    placed = true;
                }
            }
        }
    }

    
    private void placeSnake(Board board) {
    	boolean placed = false;
        int attempts = 0;
        final int max_attemps = 100;

        while (!placed && attempts < max_attemps) {
        	
            Direction direction = Direction.right;
            Direction bodyDirection = Direction.left;
            
            Position head = RandomPosition.randomFreePosition(board);

            LinkedList<Position> body = new LinkedList<Position>();
            body.add(head);

            // construction of the body (and verification)
            boolean valid = true;
            Position constructBody = head;
            
            for (int i = 0; i < 4; i++) {
            	constructBody = constructBody.changePosition(bodyDirection);

                if (!board.isFree(constructBody)) {
                    valid = false;
                    break;
                }
                body.add(constructBody);
            }
            
            // verification of the next positions
            Position nextHead = head.changePosition(direction);
            if (!board.isFree(nextHead)) {
                valid = false;
            }

            if (valid) {
                Snake snake = new Snake(Color.GREEN, body, direction);
                board.setSnake(snake);
                placed = true;
            }
            attempts++;
        }
    }
        
    private void placeFood(Board board) {
    	Position randomPosition = RandomPosition.randomFreePosition(board);
    	if (randomPosition != null) {
    	    board.setFood(new Food(Color.red, randomPosition));
    	}
    }
}

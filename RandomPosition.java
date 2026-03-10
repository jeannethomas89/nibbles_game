import java.util.ArrayList;

public class RandomPosition {
	
    public static Position randomFreePosition(Board board) {
    	ArrayList<Position> freePositions = new ArrayList<>();
        for (int row = 0; row < board.getRows(); row++) {
            for (int col = 0; col < board.getCols(); col++) {
                Position position = new Position(row, col);
                if (board.isFree(position)) {
                    freePositions.add(position);
                }
            }
        }

        if (freePositions.isEmpty()) {
            return null; 
        }

        int index = (int) (freePositions.size()*Math.random());
        return freePositions.get(index);
    }
}

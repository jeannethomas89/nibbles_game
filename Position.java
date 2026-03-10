import java.util.List;

public class Position {
	private int row;
	private int col;
	
	public Position(int positionrow, int positioncol) {
		row = positionrow;
		col = positioncol;
	}
	
	public int getRow() {
		return row;
	}
	
	public int getCol() {
		return col; 
	}
	
	public Position changePosition(Direction direction) {
	    return new Position(row + direction.directionRow, col + direction.directionCol);
	}
	
	public static boolean containsPosition(List<Position> list, Position posToCheck) {
		if (list == null) {
            return false;
        }

        for (Position p : list) {
            if (p.getRow() == posToCheck.getRow() && p.getCol() == posToCheck.getCol()) {
                return true;
            }
        }
        return false;
    }

}

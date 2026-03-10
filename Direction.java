public enum Direction {
	left(0, -1),
    right(0, 1),
    up(-1, 0),
    down(1, 0);
    
    public int directionRow;
    public int directionCol;

    Direction(int dRow, int dCol) {
        directionRow = dRow;
        directionCol = dCol;
    }
}

//check if it can be changed
import java.awt.Color;
import java.util.ArrayList;

public class Wall extends BoardObjects {
	
	private Position start;
    private int length;
    private Direction direction;

	public Wall(Color colorObject,Position firstPosition, int lengthWall, Direction dirWall ) {
		super(colorObject);
		start = firstPosition;
		length = lengthWall;
		direction = dirWall;
	}

	//this method recover all the position of the wall in a list
	public ArrayList<Position> getPositions() {
        ArrayList<Position> listPositions = new ArrayList<Position>();
        Position firstPosition = start;
        for (int i = 0; i < length; i++) {
            listPositions.add(firstPosition);
            firstPosition = firstPosition.changePosition(direction);
        }
        return listPositions;
    }

	@Override
	public void draw(BoardPanel panel) {
		for (Position position : getPositions()) {
            panel.drawRectangle(position.getRow(), position.getCol(), color, 100);
        }
	}
}

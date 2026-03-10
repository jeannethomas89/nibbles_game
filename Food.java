import java.awt.Color;

public class Food extends BoardObjects {

    private Position position;

    public Food(Color color, Position positionFood) {
        super(color);
        position = positionFood;
    }

    public Position getPosition() {
        return position;
    }

    public void setPosition(Position positionFood) {
        position = positionFood;
    }

    @Override
    public void draw(BoardPanel panel) {
        panel.drawOval(position.getRow(), position.getCol(), color, 100);
    }
}
import java.awt.Color;

public abstract class BoardObjects {
	
	protected Color color;

    public BoardObjects(Color colorObject) {
        color = colorObject;
    }

    public Color getColor() {
        return color;
    }
	
    public abstract void draw(BoardPanel panel);
}

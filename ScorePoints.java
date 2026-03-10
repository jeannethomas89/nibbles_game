public class ScorePoints {

    private int fruitsEaten;

    public ScorePoints() {
        fruitsEaten = 0;
    }
    
    public int getFruitsEaten() {
        return fruitsEaten;
    }

    public void fruitEaten() {
        fruitsEaten++;
    }

    public void reset() {
        fruitsEaten = 0;
    }
}

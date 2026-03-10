public class Level {

    private int currentLevel;
    private int fruitsToNextLevel;

    public Level(int fruitsPerLevel) {
        currentLevel = 1;
        fruitsToNextLevel = fruitsPerLevel;
    }
    
    public int getCurrentLevel() {
        return currentLevel;
    }

    public boolean shouldChangeLevel(int fruitsEaten) {
        if(fruitsEaten >= fruitsToNextLevel) {
        	return true;
        }
        else {
        	return false;
        }
    }

    public void nextLevel() {
        currentLevel++;
    }

    public void reset() {
        currentLevel = 1;
    }
}

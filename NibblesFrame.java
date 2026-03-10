import java.awt.event.KeyEvent;

public class NibblesFrame extends KeyAnimationBoardFrame  {
	private Board board;
	private Game game;
	private int fruitsEaten = 0;
	private int lastLevel = 1;
	public NibblesFrame() {
		   super("Nibbles", 20, 40, 25);
		}
	
	@Override
	protected void animateInit() {
	   BoardInitialization init = new BoardInitialization();
	   board = init.createGame(20,40, getBoardPanel());
	   game = new Game(board);
	   board.draw();
	   setAnimationDelay(450);
	}

	@Override
	protected void animateNext() {
	   if (!game.isGameOver()) {
	      game.update();
	      
	      if (game.getCurrentLevel() > lastLevel) {
              lastLevel = game.getCurrentLevel();
              
              long newDelay = Math.max(100, getAnimationDelay() - 50);
              setAnimationDelay(newDelay);
              
              System.out.println("Passage au niveau " + lastLevel + " - Vitesse : " + newDelay);
          }

          setTitle("Points : " + game.getScore() + " | Level : " + lastLevel);
          board.draw();

	   } else {
	      stopAnimation();
	   }
	}
	
	@Override
	protected void animateFinal() {
	   System.out.println("Game Over");
	}
	
	@Override
	protected void processKey(KeyEvent e) {
	    int keyCode = e.getKeyCode();
	    Snake snake = board.getSnake(); 

	    if (snake == null) {
	    	return;
	    }

	    Direction currentDir = snake.getDirection();

	    switch (keyCode) {
	        case KeyEvent.VK_UP:
	            // we can go up only if we not go down
	        	if (currentDir != Direction.down) {
	                snake.setDirection(Direction.up);
	            }
	            break;
	            
	        case KeyEvent.VK_DOWN:
	            if (currentDir != Direction.up) {
	                snake.setDirection(Direction.down);
	            }
	            break;
	            
	        case KeyEvent.VK_LEFT:
	            if (currentDir != Direction.right) {
	                snake.setDirection(Direction.left);
	            }
	            break;
	            
	        case KeyEvent.VK_RIGHT:
	            if (currentDir != Direction.left) {
	                snake.setDirection(Direction.right);
	            }
	            break;
	            
	        // clic on the key space to pause the game
	        case KeyEvent.VK_SPACE:
	        	if(!isAnimationPaused()) {
		        	pauseAnimation();
	        	}
	        	else {
	        		playAnimation();
	        	}
	        	break;
	    }
	}

	public static void main(String[] args) {
		NibblesFrame frame = new NibblesFrame();
		frame.start();
	}
}
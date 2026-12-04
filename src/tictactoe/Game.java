package tictactoe;

public class Game {
    private final Player playerX;
    private final Player playerO;
    private Board board;
    private Player currentPlayer;
    private GameState state;
    private  Player winner;
    private int gameNumber;
    
    public Game(Player playerX, Player playerO) {
        this.playerX = playerX;
        this.playerO = playerO;
        gameNumber = 0;
        this.restart();
    }

    void makeMove(Player player, int r, int c) {
        if (state != GameState.IN_PROGRESS) throw new IllegalStateException("Game is already over. Please restart");
        if(player != currentPlayer) throw new IllegalStateException("Wrong player making move.");
        
        board.place(r, c, player.symbol());
        
        if (board.hasWon(player.symbol())) {
            state = GameState.WON;
            winner = player;
        } else if (board.isFull()){
            state = GameState.DRAW;
        } else {
            currentPlayer = (currentPlayer==playerX) ? playerO : playerX;
        }
    }

    public void restart() {
        board = new Board();
        currentPlayer = playerX;
        state = GameState.IN_PROGRESS;
        winner = null;
        gameNumber++;
        System.out.println("**********");
        System.out.println("Starting Game Number: " + gameNumber);
    }

    public Player getCurrentPlayer() {
        return currentPlayer;
    }

    public GameState getState() {
        return state;
    }

    public Player getWinner() {
        return winner;
    }

    
}

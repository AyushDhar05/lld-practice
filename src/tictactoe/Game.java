package tictactoe;

import java.util.EnumSet;

public class Game {
    private final Player playerX;
    private final Player playerO;
    private Board board;
    private Player currentPlayer;
    private GameState state;
    private  Player winner;
    private int turnCnt;
    private boolean keepPlaying;
    
    public Game(Player playerX, Player playerO) {
        this.playerX = playerX;
        this.playerO = playerO;
        board = new Board();
        turnCnt = 0;
        currentPlayer = playerX;
        keepPlaying = true;
    }

    public boolean isKeepPlaying() {
        return keepPlaying;
    }

    void makeMove(Player player, int r, int c) {
        if (state != GameState.IN_PROGRESS) throw new IllegalStateException("Game is already over. Please restart");
        Player playerTurn = turnCnt % 2 == 0 ? playerX: playerO;
        if(playerTurn != player) throw new IllegalStateException("Wrong player making move.");
        
        try {
            board.place(r, c, player.symbol());
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        
        if (board.hasWon(player.symbol())) {
            state = GameState.WON;
            winner = player;
        } else if (board.isFull()){
            state = GameState.DRAW;
        } else {
            turnCnt++;
        }
    }

    public void restart() {
        board = new Board();
        currentPlayer = playerX;
        state = GameState.IN_PROGRESS;
        winner = null;
        turnCnt = 0;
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

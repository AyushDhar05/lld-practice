package tictactoe;

/*
requirements:
- 2 players play on 3*3 alternatively placing X and 0 symbols
- 3 in a line horizontally vertically diagonally wins
- game is completed when one player has won or board is full and a draw
- invalid moves (out of range, out of turn, after game, upon occupied cells) give state exception


out of scope:
- n*n board
- 2+players
- AI players
- undo
- over network play
- multithreaded
- UI
*/


public class Main {
    public static void main(String[] args) {
            Player Adam = new Player("Adam", Symbol.X);
            Player Eve = new Player("Eve", Symbol.O);
            
            Game game = new Game(Adam, Eve);
        
        try { // winning along diagonal
            info(game);
            game.makeMove(Adam, 0, 0); info(game);
            game.makeMove(Eve, 1, 0); info(game);
            game.makeMove(Adam, 1, 1); info(game);
            game.makeMove(Eve, 2, 0); info(game);
            game.makeMove(Adam, 2, 2); info(game);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        game.restart();

        try { // draw
            info(game);
            game.makeMove(Adam, 0, 0); info(game);
            game.makeMove(Eve, 1, 1); info(game);
            game.makeMove(Adam, 1, 0); info(game);
            game.makeMove(Eve, 2, 0); info(game);
            game.makeMove(Adam, 0, 2); info(game);
            game.makeMove(Eve, 0, 1); info(game);
            game.makeMove(Adam, 2, 1); info(game);
            game.makeMove(Eve, 2, 2); info(game);
            game.makeMove(Adam, 1, 2); info(game);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        game.restart();
        try { // illegal: occupied
            info(game);
            game.makeMove(Adam, 0, 0); info(game);
            game.makeMove(Eve, 0, 0); info(game);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        game.restart();
        try { // illegal: out of range
            info(game);
            game.makeMove(Adam, 0, 0); info(game);
            game.makeMove(Eve, 3, 0); info(game);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        game.restart();
        try { // illegal: wrong player
            info(game);
            game.makeMove(Adam, 0, 0); info(game);
            game.makeMove(Adam, 0, 0); info(game);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        game.restart();
        try { // illegal: move after game is over
            info(game);
            game.makeMove(Adam, 0, 0); info(game);
            game.makeMove(Eve, 1, 0); info(game);
            game.makeMove(Adam, 1, 1); info(game);
            game.makeMove(Eve, 2, 0); info(game);
            game.makeMove(Adam, 2, 2); info(game);
            game.makeMove(Eve, 1, 2); info(game);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }


    }

    static void info(Game g) {
        System.out.println("Game State: " + g.getState() + " & Current Player: " + g.getCurrentPlayer() + "!");
        System.out.println("------");
    }
}

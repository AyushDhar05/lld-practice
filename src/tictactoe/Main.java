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

            game.makeMove(Adam, 0, 0);
            game.makeMove(Eve, 0, 1);
            game.makeMove(Adam, 1, 0);
            game.makeMove(Eve, 1, 1);
    }
}

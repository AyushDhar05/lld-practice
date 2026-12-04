package tictactoe;

public class Board {
    Symbol[][] cells;
    int filled;

    public Board() {
        this.cells = new Symbol[3][3];
        filled = 0;
    }

    boolean canPlace(int r, int c) {
        if (r < 0 || r > 2 || c < 0 || c > 2) return false;
        if (cells[r][c] != null) return false;
        return true;
    }

    void place(int r, int c, Symbol symbol) {
        if(!canPlace(r, c)) throw new IllegalArgumentException("Row or Column placement is invalid.");
        cells[r][c] = symbol;
        filled++;
    }

    boolean hasWon(Symbol symbol) {
        for(int r = 0; r < 3; r++) {
            boolean flag = true;
            for(int c = 0; c < 3; c++) {
                if (cells[r][c] != symbol) flag = false;
            }
            if (flag) return true;
        }

        for(int c = 0; c < 3; c++) {
            boolean flag = true;
            for(int r = 0; r < 3; r++) {
                if (cells[r][c] != symbol) flag = false;
            }
            if (flag) return true;
        }

        if(cells[0][0] == symbol && cells[1][1] == symbol && cells[2][2] == symbol) return true;
        if(cells[0][2] == symbol && cells[1][1] == symbol && cells[2][0] == symbol) return true;

        return false;
    }

    boolean isFull() {
        return filled == 9;
    }

    
}

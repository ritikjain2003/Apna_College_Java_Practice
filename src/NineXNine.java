import java.util.*;
import java.util.Scanner;
public class NineXNine {
    static final int SIZE = 9;
    static final int SUBGRID = 3;
    static class Cell {
        int row, col, value;
        boolean isFixed;
        boolean isHint;
        Cell(int row, int col, int value, boolean isFixed, boolean isHint) {
            this.row = row;
            this.col = col;
            this.value = value;
            this.isFixed = isFixed;
            this.isHint = isHint;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Cell[][] board = new Cell[SIZE][SIZE];
        List<Cell> editableCells = new ArrayList<>();
        for (int i = 0; i < SIZE; i++) {
            String[] line = sc.nextLine().trim().split(" ");
            for (int j = 0; j < SIZE; j++) {
                String s = line[j];
                boolean isFixed = false, isHint = false;
                int value;
                if (s.endsWith("0") && s.length() > 1) {
                    isHint = true;
                    s = s.substring(0, s.length() - 1);
                } else if (s.startsWith("0") && s.length() > 1) {
                    s = s.substring(1); // editable cell
                } else {
                    isFixed = true;
                }
                value = Integer.parseInt(s);
                Cell cell = new Cell(i, j, value, isFixed, isHint);
                board[i][j] = cell;
                if (!isFixed) editableCells.add(cell);
            }
        }
        String[] allowedList = sc.nextLine().trim().split(" ");
        Set<Integer> allowedHints = new HashSet<>();
        for (String s : allowedList) {
            allowedHints.add(Integer.parseInt(s));
        }
        int k = Integer.parseInt(sc.nextLine().trim());
        List<int[]> wrongCells = new ArrayList<>();
        if (isValid(board, allowedHints, wrongCells)) {
            if (wrongCells.isEmpty()) {
                System.out.println("Won");
            } else if (wrongCells.size() <= k) {
                for (int[] cell : wrongCells) {
                    System.out.println(cell[0] + " " + cell[1]);
                }
            } else {
                System.out.println("Impossible");
            }
        } else {
            System.out.println("Impossible");
        }
    }
    static boolean isValid(Cell[][] board, Set<Integer> allowedHints, List<int[]> wrongCells) {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                Cell cell = board[i][j];
                if (cell.value == 0) continue;
                int temp = cell.value;
                board[i][j].value = 0;
                if (!cell.isFixed && !isSafe(board, i, j, temp)) {
                    wrongCells.add(new int[]{i, j});
                }
                board[i][j].value = temp;
            }
        }
        return true;
    }
    static boolean isSafe(Cell[][] board, int row, int col, int num) {
        for (int i = 0; i < SIZE; i++) {
            if (board[row][i].value == num || board[i][col].value == num)
                return false;
        }
        int startRow = (row / SUBGRID) * SUBGRID;
        int startCol = (col / SUBGRID) * SUBGRID;
        for (int i = 0; i < SUBGRID; i++) {
            for (int j = 0; j < SUBGRID; j++) {
                if (board[startRow + i][startCol + j].value == num)
                    return false;
            }
        }
        return true;
    }
}


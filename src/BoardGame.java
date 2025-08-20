import java.util.*;
import java.util.LinkedList;

public class BoardGame {
    static class GridCell {
        int x, y, steps;

        GridCell(int x, int y, int steps) {
            this.x = x;
            this.y = y;
            this.steps = steps;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int M = sc.nextInt();
        int N = sc.nextInt();
        int[][] grid = new int[M][N];

        for (int i = 0; i < M; i++)
            for (int j = 0; j < N; j++)
                grid[i][j] = sc.nextInt();

        int srcX = sc.nextInt();
        int srcY = sc.nextInt();
        int destX = sc.nextInt();
        int destY = sc.nextInt();
        int dx = sc.nextInt();
        int dy = sc.nextInt();

        int result = FindPathSteps(grid, M, N, srcX, srcY, destX, destY, dx, dy);
        System.out.println(result);
    }

    static int FindPathSteps(int[][] grid, int M, int N, int sx, int sy, int dx, int dy, int moveX, int moveY) {
        boolean[][] visited = new boolean[M][N];
        Queue<GridCell> queue = new LinkedList<>();
        queue.add(new GridCell(sx, sy, 0));
        visited[sx][sy] = true;

        int[][] directions = {
                { moveX, moveY },
                { moveY, -moveX },
                { -moveY, moveX },
                { -moveX, -moveY }
        };

        while (!queue.isEmpty()) {
            GridCell curr = queue.poll();

            if (curr.x == dx && curr.y == dy)
                return curr.steps;

            for (int[] dir : directions) {
                int nx = curr.x + dir[0];
                int ny = curr.y + dir[1];

                if (isValidMove(nx, ny, M, N, grid, visited)) {
                    visited[nx][ny] = true;
                    queue.add(new GridCell(nx, ny, curr.steps + 1));
                }
            }
        }

        return -1;
    }

    static boolean isValidMove(int x, int y, int M, int N, int[][] grid, boolean[][] visited) {
        return x >= 0 && x < M && y >= 0 && y < N && grid[x][y] == 0 && !visited[x][y];
    }
}

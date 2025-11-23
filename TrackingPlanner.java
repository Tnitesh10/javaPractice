import java.util.*;

public class TrackingPlanner {
    static int N, M;
    static char[][] fullPlan;
    static char[][][] sheets;
    static int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}}; // Up, Down, Left, Right
    static int minDistance = Integer.MAX_VALUE;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input dimensions
        N = scanner.nextInt();
        M = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        // Read the full plan
        fullPlan = new char[N][N];
        for (int i = 0; i < N; i++) {
            fullPlan[i] = scanner.nextLine().toCharArray();
        }

        // Divide the full plan into sheets
        int sheetCount = (N / M) * (N / M);
        sheets = new char[sheetCount][M][M];
        int idx = 0;
        for (int i = 0; i < N; i += M) {
            for (int j = 0; j < N; j += M) {
                for (int x = 0; x < M; x++) {
                    for (int y = 0; y < M; y++) {
                        sheets[idx][x][y] = fullPlan[i + x][j + y];
                    }
                }
                idx++;
            }
        }

        // Rearrange sheets and calculate shortest path
        boolean[] used = new boolean[sheetCount];
        char[][] rearrangedPlan = new char[N][N];
        rearrangedPlan(0, 0, 0, rearrangedPlan, used);
        System.out.println(minDistance);
    }

    // Rearrange the sheets to find the shortest path
    static void rearrangedPlan(int x, int y, int placed, char[][] plan, boolean[] used) {
        if (x == N && y == 0) {
            // Completed placing sheets, calculate distance
            int dist = calculateDistance(plan);
            if (dist != -1) {
                minDistance = Math.min(minDistance, dist);
            }
            return;
        }

        for (int i = 0; i < sheets.length; i++) {
            if (!used[i]) {
                used[i] = true;

                // Place the sheet in the plan
                for (int a = 0; a < M; a++) {
                    for (int b = 0; b < M; b++) {
                        plan[x + a][y + b] = sheets[i][a][b];
                    }
                }

                // Move to the next position
                if (y + M < N) {
                    rearrangedPlan(x, y + M, placed + 1, plan, used);
                } else if (x + M < N) {
                    rearrangedPlan(x + M, 0, placed + 1, plan, used);
                }

                // Undo the placement for backtracking
                for (int a = 0; a < M; a++) {
                    for (int b = 0; b < M; b++) {
                        plan[x + a][y + b] = ' ';
                    }
                }

                used[i] = false;
            }
        }
    }

    // Calculate the shortest distance from S to D using BFS
    static int calculateDistance(char[][] plan) {
        int startX = -1, startY = -1, endX = -1, endY = -1;

        // Locate S and D
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                if (plan[i][j] == 'S') {
                    startX = i;
                    startY = j;
                } else if (plan[i][j] == 'D') {
                    endX = i;
                    endY = j;
                }
            }
        }

        // BFS to find the shortest path
        Queue<int[]> queue = new LinkedList<>();
        boolean[][] visited = new boolean[N][N];
        queue.add(new int[]{startX, startY, 0});
        visited[startX][startY] = true;

        while (!queue.isEmpty()) {
            int[] curr = queue.poll();
            int x = curr[0], y = curr[1], dist = curr[2];

            // If we reached D
            if (x == endX && y == endY) {
                return dist + 1; // Include D in the distance
            }

            // Explore neighbors
            for (int[] dir : directions) {
                int nx = x + dir[0];
                int ny = y + dir[1];

                if (nx >= 0 && ny >= 0 && nx < N && ny < N && !visited[nx][ny] && plan[nx][ny] == 'T') {
                    queue.add(new int[]{nx, ny, dist + 1});
                    visited[nx][ny] = true;
                }
            }
        }

        return -1; // No valid path found
    }
}

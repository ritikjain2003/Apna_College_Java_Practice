import java.util.*;

public class ConflictFreeTeam {
    static int n, c;
    static List<Integer>[] graph;
    static int[] expertise;
    static boolean[] visited;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        c = sc.nextInt();
        graph = new ArrayList[n];
        for (int i = 0; i < n; i++)
            graph[i] = new ArrayList<>();
        for (int i = 0; i < c; i++) {
            int u = sc.nextInt() - 1;
            int v = sc.nextInt() - 1;
            graph[u].add(v);
            graph[v].add(u);
        }
        expertise = new int[n];
        for (int i = 0; i < n; i++) {
            expertise[i] = sc.nextInt();
        }
        visited = new boolean[n];
        int totalMax = 0;

        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                List<Integer> component = new ArrayList<>();
                dfs(i, component);

                int best = getBestExpertise(component);
                totalMax += best;
            }
        }
        System.out.println(totalMax);
    }
    static void dfs(int u, List<Integer> component) {
        visited[u] = true;
        component.add(u);
        for (int v : graph[u]) {
            if (!visited[v]) {
                dfs(v, component);
            }
        }
    }
    static int getBestExpertise(List<Integer> component) {
        int size = component.size();
        if (size <= 20) {
            int maxSum = 0;
            int totalSubsets = 1 << size;
            for (int mask = 0; mask < totalSubsets; mask++) {
                boolean valid = true;
                int sum = 0;
                for (int i = 0; i < size && valid; i++) {
                    if ((mask & (1 << i)) != 0) {
                        int u = component.get(i);
                        sum += expertise[u];
                        for (int j = i + 1; j < size; j++) {
                            if ((mask & (1 << j)) != 0) {
                                int v = component.get(j);
                                if (graph[u].contains(v)) {
                                    valid = false;
                                    break;
                                }
                            }
                        }
                    }
                }
                if (valid) {
                    maxSum = Math.max(maxSum, sum);
                }
            }
            return maxSum;
        } else {
            component.sort((a, b) -> Integer.compare(expertise[b], expertise[a]));
            boolean[] picked = new boolean[n];
            boolean[] blocked = new boolean[n];
            int sum = 0;
            for (int u : component) {
                if (!blocked[u]) {
                    picked[u] = true;
                    sum += expertise[u];
                    for (int v : graph[u]) {
                        blocked[v] = true;
                    }
                }
            }
            return sum;
        }
    }
}


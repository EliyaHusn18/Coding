package BacktrackingExpl;
import java.util.*;

public class MaritimeReliefRouteOptimization {

    static int[][] distanceMatrix = {
        {0, 15, 25, 35},
        {15, 0, 30, 28},
        {25, 30, 0, 20},
        {35, 28, 20, 0}
    };

    static String[] locations = {"Port A", "Port B", "Relief Center C", "Relief Center D"};

    // Backtracking TSP
    public static String backtrackingTSP(int[][] dist) {
        boolean[] visited = new boolean[dist.length];
        visited[0] = true; // start from Port A
        StringBuilder bestPath = new StringBuilder();
        List<Integer> currentPath = new ArrayList<>();
        currentPath.add(0);
        int minCost = tspBacktracking(0, dist, visited, dist.length, 1, 0, currentPath, bestPath);
        return "Backtracking TSP Route: " + bestPath.toString() + " | Total Distance: " + minCost + " nm";
    }

    private static int tspBacktracking(int pos, int[][] dist, boolean[] visited, int n,
                                       int count, int cost, List<Integer> currentPath,
                                       StringBuilder bestPath) {

        if (count == n && dist[pos][0] > 0) {
            int totalCost = cost + dist[pos][0];
            currentPath.add(0);

            StringBuilder route = new StringBuilder();
            for (int i = 0; i < currentPath.size(); i++) {
                route.append(locations[currentPath.get(i)]);
                if (i < currentPath.size() - 1) route.append(" -> ");
            }

            // Update the better best route
            if (bestPath.length() == 0 || totalCost < getCostFromPath(bestPath.toString(), dist)) {
                bestPath.setLength(0);
                bestPath.append(route);
            }

            currentPath.remove(currentPath.size() - 1);
            return totalCost;
        }

        int minCost = Integer.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            if (!visited[i] && dist[pos][i] > 0) {
                visited[i] = true;
                currentPath.add(i);
                int tempCost = tspBacktracking(i, dist, visited, n, count + 1,
                        cost + dist[pos][i], currentPath, bestPath);
                minCost = Math.min(minCost, tempCost);
                visited[i] = false;
                currentPath.remove(currentPath.size() - 1);
            }
        }
        return minCost;
    }

    // function to calculate the cost from a path string
    private static int getCostFromPath(String pathStr, int[][] dist) {
        String[] nodes = pathStr.split(" -> ");
        int cost = 0;
        for (int i = 0; i < nodes.length - 1; i++) {
            int from = findIndex(nodes[i]);
            int to = findIndex(nodes[i + 1]);
            cost += dist[from][to];
        }
        return cost;
    }

    private static int findIndex(String name) {
        for (int i = 0; i < locations.length; i++) {
            if (locations[i].equals(name)) return i;
        }
        return -1;
    }

    // ---------------- MAIN METHOD ----------------
    public static void main(String[] args) {
        System.out.println(backtrackingTSP(distanceMatrix));
    }
}

/*import java.util.*;

public class Demo {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        String[] inputRows = new String[n];
        for (int i = 0; i < n; i++) {
            inputRows[i] = sc.nextLine();
        }
        sc.close();

        
        char[][] typeGrid = new char[n][n]; 
        int[][] idGrid = new int[n][n];
        Map<Integer, Character> brickTypes = new HashMap<>(); 
        
        int brickIdCounter = 0;
        int sourceId = -1;
        int destId = -1;

 
        for (int i = 0; i < n; i++) {
            String rowStr = inputRows[i];
            int col = 0;
            int k = 0;
            while (k < rowStr.length()) {
                int count = Character.getNumericValue(rowStr.charAt(k++));
                char type = rowStr.charAt(k++);
                
                brickIdCounter++;
                brickTypes.put(brickIdCounter, type);

                if (type == 'S') {
                    sourceId = brickIdCounter;
                } else if (type == 'D') {
                    destId = brickIdCounter;
                }

                for (int l = 0; l < count; l++) {
                    if (i < n && col < n) {
                        typeGrid[i][col] = type;
                        idGrid[i][col] = brickIdCounter;
        			                col++;
                    }
                }
            }
        }

        
        Map<Integer, Set<Integer>> adj = new HashMap<>();
        int[] dr = {-1, 1, 0, 0}; 
        int[] dc = {0, 0, -1, 1};

        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
               
                if (typeGrid[r][c] == 'R') {
                    continue;
                }

                int currentId = idGrid[r][c];
                adj.putIfAbsent(currentId, new HashSet<>());

                for (int i = 0; i < 4; i++) {
                    int nr = r + dr[i];
                    int nc = c + dc[i];

                   
                    if (nr >= 0 && nr < n && nc >= 0 && nc < n) {
                       
                        int neighborId = idGrid[nr][nc];
                        if (neighborId != currentId && typeGrid[nr][nc] != 'R') {
                            adj.get(currentId).add(neighborId);
                        }
                    }
                }
            }
        }

       
        Queue<int[]> queue = new LinkedList<>(); 
        Map<Integer, Integer> costMap = new HashMap<>();

        queue.offer(new int[]{sourceId, 0});
        costMap.put(sourceId, 0);

        int finalCost = -1;
        while (!queue.isEmpty()) {
            int[] current = queue.poll();
            int currentId = current[0];
            int currentCost = current[1];

            if (currentId == destId) {
                finalCost = currentCost;
                break;
            }

            if (adj.containsKey(currentId)) {
                for (int neighborId : adj.get(currentId)) {
                    if (!costMap.containsKey(neighborId)){
                        int newCost = currentCost + (brickTypes.get(neighborId) == 'G' ? 1 : 0);
                        costMap.put(neighborId, newCost);
                        queue.offer(new int[]{neighborId, newCost});
                    }
                }
            }
        }

        System.out.println(finalCost);
    }
}*/




import java.util.*;

public class Demo {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        String[] inputRows = new String[n];
        for (int i = 0; i < n; i++) {
            inputRows[i] = sc.nextLine();
        }
        sc.close();

        // Data structures to represent the wall
        char[][] typeGrid = new char[n][n]; // Stores 'G', 'R', 'S', 'D' for each cell
        int[][] idGrid = new int[n][n];     // Stores a unique ID for each brick
        Map<Integer, Character> brickTypes = new HashMap<>(); // Maps brick ID to its type

        int brickIdCounter = 0;
        int sourceId = -1;
        int destId = -1;

        // 1. Parse the input and build the grid representations
        for (int i = 0; i < n; i++) {
            String rowStr = inputRows[i];
            int col = 0;
            int k = 0;
            while (k < rowStr.length()) {
                int count = Character.getNumericValue(rowStr.charAt(k++));
                char type = rowStr.charAt(k++);

                brickIdCounter++;
                brickTypes.put(brickIdCounter, type);

                if (type == 'S') {
                    sourceId = brickIdCounter;
                } else if (type == 'D') {
                    destId = brickIdCounter;
                }

                for (int l = 0; l < count; l++) {
                    if (i < n && col < n) {
                        typeGrid[i][col] = type;
                        idGrid[i][col] = brickIdCounter;
                        col++;
                    }
                }
            }
        }

        // 2. Build an adjacency list for the "brick graph"
        Map<Integer, Set<Integer>> adj = new HashMap<>();
        int[] dr = {-1, 1, 0, 0}; // Directions: Up, Down, Left, Right
        int[] dc = {0, 0, -1, 1};

        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                if (typeGrid[r][c] == 'R') {
                    continue;
                }

                int currentId = idGrid[r][c];
                adj.putIfAbsent(currentId, new HashSet<>());

                for (int i = 0; i < 4; i++) {
                    int nr = r + dr[i];
                    int nc = c + dc[i];

                    if (nr >= 0 && nr < n && nc >= 0 && nc < n) {
                        int neighborId = idGrid[nr][nc];
                        if (neighborId != currentId && typeGrid[nr][nc] != 'R') {
                            adj.get(currentId).add(neighborId);
                        }
                    }
                }
            }
        }

        // 3. Perform Dijkstra's algorithm to find the shortest path
        // Use a PriorityQueue to always explore the path with the minimum current cost.
        // Array stores {cost, brickId}
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        Map<Integer, Integer> costMap = new HashMap<>(); // Tracks the minimum cost to reach each brick

        // Start from the source with cost 0
        pq.offer(new int[]{0, sourceId});
        costMap.put(sourceId, 0);

        int finalCost = -1;
        while (!pq.isEmpty()) {
            int[] current = pq.poll();
            int currentCost = current[0];
            int currentId = current[1];

            // If we've found a shorter path to this brick already, skip
            if (currentCost > costMap.getOrDefault(currentId, Integer.MAX_VALUE)) {
                continue;
            }

            // If we reached the destination, we have our answer
            if (currentId == destId) {
                finalCost = currentCost;
                break;
            }

            if (adj.containsKey(currentId)) {
                for (int neighborId : adj.get(currentId)) {
                    // Cost increases by 1 only if the neighbor brick is Green
                    int newCost = currentCost + (brickTypes.get(neighborId) == 'G' ? 1 : 0);

                    // If we found a cheaper path to the neighbor, update it and add to the queue
                    if (newCost < costMap.getOrDefault(neighborId, Integer.MAX_VALUE)) {
                        costMap.put(neighborId, newCost);
                        pq.offer(new int[]{newCost, neighborId});
                    }
                }
            }
        }

        System.out.println(finalCost);
    }
}

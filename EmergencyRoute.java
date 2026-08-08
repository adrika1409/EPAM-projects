import java.util.*;

public class EmergencyRoute {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();
        int d = sc.nextInt();

        ArrayList<Integer>[] graph = new ArrayList[n + 1];

        for (int i = 1; i <= n; i++) {
            graph[i] = new ArrayList<>();
        }

        for (int i = 0; i < m; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();

            graph[u].add(v);
            graph[v].add(u);
        }

        int[] distance = new int[n + 1];

        Arrays.fill(distance, -1);

        Queue<Integer> queue = new LinkedList<>();

        distance[1] = 0;
        queue.add(1);

        while (!queue.isEmpty()) {

            int current = queue.poll();

            for (int neighbour : graph[current]) {

                if (distance[neighbour] == -1) {

                    distance[neighbour] = distance[current] + 1;

                    queue.add(neighbour);
                }
            }
        }

        int count = 0;

        for (int i = 1; i <= n; i++) {

            if (distance[i] != -1 && distance[i] <= d) {
                count++;
            }
        }

        System.out.println(count);

        sc.close();
    }
}

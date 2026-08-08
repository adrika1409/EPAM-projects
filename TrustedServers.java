import java.util.*;

public class TrustedServers {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        long k = sc.nextLong();

        long[] key = new long[n + 1];

        for (int i = 1; i <= n; i++) {
            key[i] = sc.nextLong();
        }

        List<List<Integer>> graph = new ArrayList<>();

        for (int i = 0; i <= n; i++) {
            graph.add(new ArrayList<>());
        }

        for (int i = 0; i < n - 1; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();

            graph.get(u).add(v);
            graph.get(v).add(u);
        }

        long[] pathXor = new long[n + 1];
        boolean[] visited = new boolean[n + 1];

        Queue<Integer> queue = new LinkedList<>();

        queue.add(1);
        visited[1] = true;

        pathXor[1] = 0;

        int trustedCount = 0;

        while (!queue.isEmpty()) {

            int node = queue.poll();

            if (pathXor[node] >= k) {
                trustedCount++;
            }

            for (int neighbour : graph.get(node)) {

                if (!visited[neighbour]) {

                    visited[neighbour] = true;

                    pathXor[neighbour] =
                            pathXor[node] ^ key[neighbour];

                    queue.add(neighbour);
                }
            }
        }

        System.out.println(trustedCount);

        sc.close();
    }
}

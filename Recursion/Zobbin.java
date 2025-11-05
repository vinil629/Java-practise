import java.util.*;
import java.io.*;

public class Zoobin {
    // Normalize all edges so (u,v) always has u < v and sort them
    static List<int[]> normalize(List<int[]> edges) {
        for (int[] e : edges) {
            if (e[0] > e[1]) {
                int tmp = e[0];
                e[0] = e[1];
                e[1] = tmp;
            }
        }
        edges.sort((x, y) -> {
            if (x[0] != y[0]) return Integer.compare(x[0], y[0]);
            return Integer.compare(x[1], y[1]);
        });
        return edges;
    }

    // Encode list of edges as string for hashing/visited map
    static String encode(List<int[]> edges) {
        StringBuilder sb = new StringBuilder();
        for (int[] e : edges) sb.append(e[0]).append('-').append(e[1]).append(',');
        return sb.toString();
    }

    // DFS to detect all cycles in the graph
    static void dfsCycle(
            int curr, int parent,
            List<Integer> path, Set<Integer> visited,
            Map<Integer, List<Integer>> adj,
            Set<List<Integer>> cycles,
            List<Integer> nodes)
    {
        path.add(curr);
        visited.add(curr);
        for (int nxt : adj.getOrDefault(curr, new ArrayList<>())) {
            if (nxt == parent) continue;
            if (visited.contains(nxt)) {
                int idx = path.indexOf(nxt);
                if (idx != -1) {
                    List<Integer> cycle = new ArrayList<>(path.subList(idx, path.size()));
                    if (cycle.size() >= 3) {
                        int minIndex = 0;
                        for (int i = 1; i < cycle.size(); i++) {
                            if (cycle.get(i) < cycle.get(minIndex)) minIndex = i;
                        }
                        Collections.rotate(cycle, -minIndex);
                        cycles.add(cycle);
                    }
                }
            } else if (path.size() < nodes.size()) {
                dfsCycle(nxt, curr, path, visited, adj, cycles, nodes);
            }
        }
        path.remove(path.size() - 1);
        visited.remove(curr);
    }

    public static void main(String[] args) throws Exception {
        FastScanner sc = new FastScanner(System.in);
        int a = sc.nextInt();
        List<int[]> b = new ArrayList<>();
        List<int[]> c = new ArrayList<>();
        Set<Integer> d = new TreeSet<>();

        for (int i = 0; i < a; i++) {
            int u = sc.nextInt(), v = sc.nextInt();
            b.add(new int[]{u, v});
            d.add(u);
            d.add(v);
        }

        for (int i = 0; i < a; i++) {
            int u = sc.nextInt(), v = sc.nextInt();
            c.add(new int[]{u, v});
        }

        List<Integer> nodes = new ArrayList<>(d);

        List<int[]> q = normalize(new ArrayList<>(b));
        List<int[]> o = normalize(new ArrayList<>(c));

        String start = encode(q);
        String target = encode(o);

        if (start.equals(target)) {
            System.out.println(0);
            return;
        }

        Map<String, Integer> visitedMap = new HashMap<>();
        Queue<Pair> queue = new ArrayDeque<>();
        queue.add(new Pair(q, 0));
        visitedMap.put(start, 0);

        while (!queue.isEmpty()) {
            Pair cur = queue.poll();
            List<int[]> edges = cur.edges;
            int steps = cur.steps;

            Map<Integer, List<Integer>> adj = new HashMap<>();
            for (int[] e1 : edges) {
                adj.computeIfAbsent(e1[0], k -> new ArrayList<>()).add(e1[1]);
                adj.computeIfAbsent(e1[1], k -> new ArrayList<>()).add(e1[0]);
            }

            Set<List<Integer>> cycles = new HashSet<>();
            for (int node : nodes) {
                dfsCycle(node, -1, new ArrayList<>(), new HashSet<>(), adj, cycles, nodes);
            }

            for (List<Integer> cycle : cycles) {
                Map<Integer, Integer> mapping = new HashMap<>();
                for (int node : nodes) mapping.put(node, node);
                int sz = cycle.size();
                for (int i = 0; i < sz; i++) {
                    mapping.put(cycle.get(i), cycle.get((i + 1) % sz));
                }

                List<int[]> newEdges = new ArrayList<>();
                for (int[] pair : edges) {
                    newEdges.add(new int[]{mapping.get(pair[0]), mapping.get(pair[1])});
                }
                newEdges = normalize(newEdges);
                String key = encode(newEdges);

                if (key.equals(target)) {
                    System.out.println(steps + 1);
                    return;
                }

                if (!visitedMap.containsKey(key)) {
                    visitedMap.put(key, steps + 1);
                    queue.add(new Pair(newEdges, steps + 1));
                }
            }
        }

        System.out.println(-1);
    }

    // Pair class for queue
    static class Pair {
        List<int[]> edges;
        int steps;
        Pair(List<int[]> e, int s) {
            edges = e;
            steps = s;
        }
    }

    // FastScanner for faster input reading
    static class FastScanner {
        private final InputStream in;
        private final byte[] buffer = new byte[1 << 16];
        private int ptr = 0, len = 0;

        FastScanner(InputStream is) { in = is; }

        private int readByte() throws IOException {
            if (ptr >= len) {
                ptr = 0;
                len = in.read(buffer);
                if (len <= 0) return -1;
            }
            return buffer[ptr++];
        }

        int nextInt() throws IOException {
            int c, sign = 1, val = 0;
            while ((c = readByte()) <= ' ') if (c == -1) return -1;
            if (c == '-') { sign = -1; c = readByte(); }
            do { val = val * 10 + c - '0'; } while ((c = readByte()) > ' ');
            return val * sign;
        }
    }
}

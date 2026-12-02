package Hard_II;

public class NetworkConnection {
    static int makeConnected(int n, int[][] connections) {
        if (connections.length < n-1) return -1;
        Dsu dsu = new Dsu(n);

        for (int[] connection : connections) {
            int u = connection[0];
            int v = connection[1];

            dsu.union(u,v);
        }

        return dsu.component-1;
    }

    public static void main(String[] args) {
        int n = 6;
        int[][] connections = new int[][]{{0, 1}, {0, 2}, {0, 3}, {1, 2}, {1, 3}};

        System.out.println(makeConnected(n,connections));
    }
}

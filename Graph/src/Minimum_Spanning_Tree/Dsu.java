package Minimum_Spanning_Tree;

public class Dsu {
    int[] parent;
    int[] rank;
    int[] size;

    Dsu (int n) {
        parent = new int[n];
        rank = new int[n];
        size = new int[n];

        for (int i=0; i<n; i++) {
            parent[i]= i;
            rank[i] = 0;
            size[i] = 1;
        }
    }

    int findPar (int node) {
        if (parent[node] == node) return node;

        return parent[node] = findPar(parent[node]);
    }

    void union (int u, int v) {
        int ulp_u = findPar(u);
        int ulp_v = findPar(v);

        if (ulp_u == ulp_v) return;

        if (rank[ulp_u] == rank[ulp_v]) {
            parent[ulp_v] = ulp_u;
            rank[ulp_u]++;
        } else if (rank[ulp_u] > rank[ulp_v]) {
            parent[ulp_v] = ulp_u;
        } else {
            parent[ulp_u] = ulp_v;
        }
    }

    void unionSize (int u, int v) {
        int ulp_u = findPar(u);
        int ulp_v = findPar(v);

        if (ulp_u == ulp_v) return;

        if (size[ulp_u] >= size[ulp_v]) {
            parent[ulp_v] = ulp_u;
            size[ulp_u] += size[ulp_v];
        } else {
            parent[ulp_u] = ulp_v;
            size[ulp_v] += size[ulp_u];
        }
    }
}

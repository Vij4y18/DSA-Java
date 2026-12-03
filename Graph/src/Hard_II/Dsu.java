package Hard_II;

class Dsu {
    int[] parent;
    int[] size;
    int component;
    int island;

    Dsu (int n) {
        parent = new int[n];
        size = new int[n];
        component = n;
        island = 0;

        for (int i=0; i<n; i++) {
            parent[i]= i;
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

        if (size[ulp_u] >= size[ulp_v]) {
            parent[ulp_v] = ulp_u;
            size[ulp_u] += size[ulp_v];
        } else {
            parent[ulp_u] = ulp_v;
            size[ulp_v] += size[ulp_u];
        }

        component--;
        island--;
    }
}

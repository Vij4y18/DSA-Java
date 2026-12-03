package Hard_II;

import java.util.HashSet;

public class MakeLargeIsland {
    static int largestIsland(int[][] grid) {
        int n = grid.length;
        Dsu dsu = new Dsu(n*n);

        int[] delRow = {-1,0,1,0};
        int[] delCol = {0,1,0,-1};

        // constructing individual nodes
        for (int i=0; i<n; i++) {
            for (int j=0; j<n; j++) {
                if (grid[i][j] != 1) continue;

                for (int dir=0; dir<4; dir++) {
                    int nRow = delRow[dir] + i;
                    int nCol = delCol[dir] + j;

                    if (nRow>=0 && nRow<n && nCol>=0 && nCol<n && grid[nRow][nCol] == 1) {
                        int node = (i*n) + j;
                        int adjNode = (nRow*n) + nCol;
                        dsu.union(node,adjNode);
                    }
                }
            }
        }

        // Trying out converting all the zeros
        int largestIsland = dsu.size[0];

        for(int row=0; row<n; row++) {
            for (int col=0; col<n; col++) {
                if (grid[row][col] == 0) {
                    HashSet<Integer> st = new HashSet<>();
                    int currSum = 1;
                    // explore in all directions
                    for (int i=0; i<4; i++) {
                        int nRow = delRow[i] + row;
                        int nCol = delCol[i] + col;

                        if (nRow>=0 && nRow<n && nCol>=0 && nCol<n && grid[nRow][nCol] == 1) {
                            int ulp_u = dsu.findPar(nRow*n + nCol);

                            if (!st.contains(ulp_u)) {
                                st.add(ulp_u);
                                currSum += dsu.size[ulp_u];
                            }
                        }
                    }
                    largestIsland = Math.max(largestIsland, currSum);
                }
            }
        }
        return largestIsland;
    }

    public static void main(String[] args) {
        int[][] grid = new int[][]{{1, 0}, {0, 1}};

        System.out.println(largestIsland(grid));
    }
}

package Hard_II;

import java.util.ArrayList;

public class No_of_Island_II {
    static ArrayList<Integer> numOfIslands(int n, int m, int[][] operators) {
        // Your code here
        Dsu dsu = new Dsu(n*m);
        int[][] grid = new int[n][m];

        int[] delRow = {-1,0,1,0};
        int[] delCol = {0,1,0,-1};
        ArrayList<Integer> res = new ArrayList<>();


        for (int[] operation : operators) {
            int row = operation[0];
            int col = operation[1];

            // if it's already a land -> skip
            if (grid[row][col] == 1) {
                res.add(dsu.island);
                continue;
            }

            // if it's water -> convert it to land
            grid[row][col] = 1;
            dsu.island++;

            int node = row * m + col;

            for (int i=0; i<4; i++) {
                int nRow = delRow[i] + row;
                int nCol = delCol[i] + col;

                if (nRow>=0 && nRow<n && nCol>=0 && nCol<m && grid[nRow][nCol] == 1) {
                    int nNode = nRow * m + nCol;
                    dsu.union(node,nNode);
                }
            }

            res.add(dsu.island);
        }

        return res;
    }

    public static void main(String[] args) {
        int n = 4;
        int m = 4;

        int[][] operators = {
                {1,1},
                {0,1},
                {3,2},
                {3,3}
        };

        System.out.println(numOfIslands(n,m,operators));
    }
}

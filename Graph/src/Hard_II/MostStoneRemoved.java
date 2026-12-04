package Hard_II;
import java.util.HashMap;

public class MostStoneRemoved {
    static int removeStones(int[][] stones) {
        int row = 0;
        int col = 0;

        // identifying max row and max col using stone coordinates
        for (int[] stone : stones) {
            row = Math.max(row, stone[0]);
            col = Math.max(col, stone[1]);
        }

        Dsu dsu = new Dsu(row + col + 1 + 1);
        HashMap<Integer, Integer> mpp = new HashMap<>();

        for (int[] stone : stones) {
            int nodeRow = stone[0];
            int nodeCol = stone[1] + row + 1;

            dsu.union(nodeRow, nodeCol);
            mpp.put(nodeRow, 1);
            mpp.put(nodeCol,1);
        }

        int cnt = 0;
        // for (Map.Entry<Integer,Integer> it : mpp.EntrySet()) {
        //     if (dsu.findPar(it.getKey()))
        // }

        for (int it : mpp.keySet()) {
            if (dsu.findPar(it) == it) {
                cnt++;
            }
        }

        return stones.length - cnt;
    }

    public static void main(String[] args) {
        int[][] stones = new int[][]{{0, 0}, {0, 1}, {1, 0}, {1, 2}, {2, 1}, {2, 2}};

        System.out.println(removeStones(stones));
    }
}

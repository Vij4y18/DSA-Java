package Hard_II;

import java.util.*;

public class AccountsMerge {
    static List<List<String>> accountsMerge(List<List<String>> accounts) {
        int n = accounts.size();
        Dsu dsu = new Dsu(n);
        HashMap<String,Integer> mapMailNode = new HashMap<>();

        // Mapping mails and connecting components using DSU
        for(int i=0; i<n; i++) {
            for (int j=1; j<accounts.get(i).size(); j++) {
                String mail = accounts.get(i).get(j);
                if (mapMailNode.containsKey(mail)) {
                    dsu.union(i,mapMailNode.get(mail));
                } else {
                    mapMailNode.put(mail,i);
                }
            }
        }

        // Merging Mails
        ArrayList<String>[] mergedMail = new ArrayList[n];
        for (int i=0; i<n; i++) mergedMail[i] = new ArrayList<>();

        for (Map.Entry<String, Integer> it : mapMailNode.entrySet()) {
            String mail = it.getKey();
            int node = dsu.findPar(it.getValue());

            mergedMail[node].add(mail);
        }

        // constructing final result using merged mails
        List<List<String>> res = new ArrayList<>();
        for (int i=0; i<n; i++) {
            if (mergedMail[i].isEmpty()) continue;

            Collections.sort(mergedMail[i]);
            List<String> temp = new ArrayList<>();
            temp.add(accounts.get(i).get(0));
            temp.addAll(mergedMail[i]);
            res.add(temp);
        }

        return res;
    }

    public static void main(String[] args) {
        // input copied from leetcode
        java.util.List<java.util.List<String>> accounts = new java.util.ArrayList<>(java.util.Arrays.asList(new java.util.ArrayList<String>(java.util.Arrays.asList("John", "johnsmith@mail.com", "john_newyork@mail.com")), new java.util.ArrayList<String>(java.util.Arrays.asList("John", "johnsmith@mail.com", "john00@mail.com")), new java.util.ArrayList<String>(java.util.Arrays.asList("Mary", "mary@mail.com")), new java.util.ArrayList<String>(java.util.Arrays.asList("John", "johnnybravo@mail.com"))));

        System.out.println(accountsMerge(accounts));
    }
}

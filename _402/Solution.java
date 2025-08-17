import java.io.*;
import java.util.ArrayList;
import java.util.StringTokenizer;

public class Solution {
    static PrintWriter pw = new PrintWriter(System.out);
    // static boolean [] visited;
    // static int [] height;

    @SuppressWarnings("unchecked")
    public static void main(String[] args) throws Exception {
        // code here
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int tc = Integer.parseInt(br.readLine());

        for (int i = 0; i < tc; i++) {

            StringTokenizer st = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st.nextToken());
            int root = Integer.parseInt(st.nextToken());

            ArrayList<Integer>[] graph = new ArrayList[n+1];
            for (int j = 0; j < graph.length; j++) {
                graph[j]=new ArrayList<>();
            }
            boolean[] visited = new boolean[n + 1];
            int[] height = new int[n + 1];

            // visited= new boolean[graph.length];
            // height= new int[graph.length];

            for (int j = 0; j < n-1; j++) {
                st = new StringTokenizer(br.readLine());
                int src = Integer.parseInt(st.nextToken());
                int dest = Integer.parseInt(st.nextToken());
                graph[src].add(dest);
                graph[dest].add(src);

            }

            dfs(graph,root,visited,height);
            pw.println("outout");
            int q = Integer.parseInt(br.readLine());
            for (int j = 0; j < q; j++) {
                int query = Integer.parseInt(br.readLine());
                pw.println(height[query]);
            }

            pw.flush();


        }
    }
    static int dfs(ArrayList<Integer>[] tree, int node, boolean[]visited, int [] height) {
        visited[node] = true;
        int maxChildHeight = 0;

        for (int child : tree[node]) {
            if (!visited[child]) {
                int childHeight = dfs(tree, child,visited,height);
                maxChildHeight = Math.max(maxChildHeight, childHeight + 1);
            }
        }

        height[node] = maxChildHeight;
        return maxChildHeight;
    }
}
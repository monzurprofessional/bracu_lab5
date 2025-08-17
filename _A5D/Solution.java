import java.io.*;
import java.nio.Buffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;
import java.util.StringTokenizer;

public class Solution {
    static PrintWriter pw = new PrintWriter(System.out);
    
    @SuppressWarnings("unchecked")
    public static void main(String[] args) throws Exception {
        // code here
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int tc = Integer.parseInt(br.readLine());
        for (int i = 0; i < tc; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st.nextToken());
            int m = Integer.parseInt(st.nextToken());
            int s = Integer.parseInt(st.nextToken());
            int d = Integer.parseInt(st.nextToken());
            int k = Integer.parseInt(st.nextToken());

            ArrayList<Integer>[] graph = new ArrayList[n+1];
            for (int j = 0; j < graph.length; j++) {
                graph[j]=new ArrayList<>();
            }
            for (int j = 0; j < m; j++) {
                st = new StringTokenizer(br.readLine());
                int src = Integer.parseInt(st.nextToken());
                int dest = Integer.parseInt(st.nextToken());
                graph[src].add(dest);

            }
            //boolean [] visited= new boolean[graph.length];
            int [] distance1 = new int[graph.length];
            int [] parent1 = new int[graph.length];
            int [] distance2 = new int[graph.length];
            int [] parent2 = new int[graph.length];
            Arrays.fill(distance1, -1);
            Arrays.fill(parent1, -1);
            Arrays.fill(distance2, -1);
            Arrays.fill(parent2, -1);
            bfs(graph, distance1, parent1, s);
            bfs(graph, distance2, parent2, k);

            if(distance1[k]==-1 || distance2[d]==-1){
                pw.println(-1);
            }else{
                pw.println(distance1[k]+distance2[d]);
                ArrayList<Integer>list1= new ArrayList<>();
                int tar1 = k;
                while (tar1!=-1) {
                    list1.add(tar1);
                    tar1=parent1[tar1];
                }

                ArrayList<Integer>list2= new ArrayList<>();
                int tar2 = d;
                while (tar2!=-1) {
                    list2.add(tar2);
                    tar2=parent2[tar2];
                }

                for (int j = list1.size()-1; j >=0; j--) {
                    pw.print(list1.get(j)+" ");
                }
                for (int j = list2.size()-2; j >=0; j--) {
                    pw.print(list2.get(j)+" ");
                }
                pw.println();
            }



        }

        pw.flush();

    }
    static void bfs(ArrayList<Integer>[]graph,int []distance, int [] parent, int src){
        boolean [] visited= new boolean[graph.length];
        Queue<Integer>q= new LinkedList<>();
        q.add(src);
        visited[src]=true;
        distance[src]=0;
        while(!q.isEmpty()){
            int curr = q.remove();
            for (int i = 0; i < graph[curr].size(); i++) {
                int neighbour = graph[curr].get(i);
                if(!visited[neighbour]){
                    visited[neighbour]=true;
                    distance[neighbour]=distance[curr]+1;
                    parent[neighbour]=curr;
                    q.add(neighbour);
                }
            }
        }
    }
}
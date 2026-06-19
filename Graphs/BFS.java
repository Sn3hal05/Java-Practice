package Graphs;
import java.util.*;

public class BFS {

    public static void bfs(int start, ArrayList<ArrayList<Integer>> graph,int n){
        
        boolean[] visited = new boolean[n];
        Queue <Integer> q= new LinkedList<>();

        q.offer(start);
        visited[start] =true;

        while(!q.isEmpty()){
            int node = q.poll();
            System.out.print(node +" ");

            for(int neighbor: graph.get(node)){
                if(!visited[neighbor]){
                    visited[neighbor] = true;
                    q.offer(neighbor);
                }
            }
        }
    }
    public static void main(String[] args){

        int n=4;
        ArrayList <ArrayList<Integer>> graph = new ArrayList<>();

        for(int i=0;i<n;i++){
            graph.add(new ArrayList<>());
        }
        graph.get(0).add(1);
        graph.get(1).add(0);

        graph.get(0).add(2);
        graph.get(2).add(0);

        graph.get(1).add(3);
        graph.get(3).add(1);

        bfs(0,graph,n);
    }
    
}

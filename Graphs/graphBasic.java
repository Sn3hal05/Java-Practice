package Graphs;
import java.util.*;

public class graphBasic {

    public static void main(String[] args){
        int n=3;

        ArrayList <ArrayList<Integer>> graph =new ArrayList<>();

        for(int i=0;i<n;i++){
            graph.add(new ArrayList<>());
        }
        graph.get(0).add(1);
        graph.get(1).add(0);
        graph.get(1).add(2);
        graph.get(2).add(1);

        for(int i = 0; i < n; i++){
            System.out.println(i + " -> " + graph.get(i));
        }


    }

    
}


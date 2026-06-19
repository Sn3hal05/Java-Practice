package Heaps;
import java.util.ArrayList;

public class Basics {

    static class MinHeaps{
        ArrayList <Integer> heap = new ArrayList<>();

         public void add(int data){
            heap.add(data);
            int child = heap.size()-1;
            int parent =(child-1)/2;

            while(heap.get(child)<heap.get(parent)){
                int temp = heap.get(parent);
                heap.set(parent,heap.get(child));
                heap.set(child,temp);

                child= parent;
                parent= (child-1)/2;
            }

        }

        public void peek(){
            System.out.println(heap.get(0));
        }

        private void heapify(int idx){
            int lChild= 2*idx+1;
            int rChild=2*idx+2;
            int minIdx=idx;

            if(lChild<heap.size() && heap.get(lChild)<heap.get(minIdx)){
                minIdx=lChild;
            }
            if(rChild<heap.size() && heap.get(rChild)<heap.get(minIdx)){
                minIdx=rChild;
            }

            if(minIdx!=idx){
                int temp = heap.get(idx);
                heap.set(idx,heap.get(minIdx));
                heap.set(minIdx,temp);
                idx=minIdx;
                heapify(idx);
            }
        }
        public void remove(){
            int child = heap.size()-1;
            int parent =0;
            //swap 1st and last element

            int temp= heap.get(parent);
            heap.set(parent,heap.get(child));
            heap.set(child,temp);

            //remove last element
            heap.remove(child);

            heapify(0);


        }

        public boolean isEmpty(){
            return heap.size()==0;
        }

    }


    public static void main(String[] args){
        MinHeaps h = new MinHeaps();

        h.add(4);
        h.add(2);
        h.add(7);
        h.add(1);
        h.add(9);
        h.add(3);
        
        while(!h.isEmpty()){
            h.peek();
            h.remove();   
        }
    }
    
}

package Sorting_Algorithms;

public class Counting_sort {

    public static int[] count_sort(int[] nums){
        int max=Integer.MIN_VALUE;

        for(int i=0;i<nums.length;i++){
            max=Math.max(max,nums[i]);
        }
        int count[]=new int[max+1];

        for(int i=0;i<nums.length;i++){
            count[nums[i]]++;

        }
        int j=0;
        for(int i=0;i<count.length;i++){
            while(count[i]>0){
                nums[j]=i;
                j++;
                count[i]--;
            }
        }

        return nums;

    }


    public static void main(String[] args) {
         int arr[] = { 1,4,1,3,2,4,3,7 };

         int sort_arr[] = count_sort(arr);

         for(int x: sort_arr){
             System.out.println(x);

         }
     }
    
}

package Sorting_Algorithms;

public class Selection_algo {
    public static int[] Selection(int nums[] ){

        for(int j=0;j<nums.length-1;j++){
            for(int i=j+1;i<nums.length;i++){
                if(nums[j]>nums[i]){
                int temp =nums[j];
                nums[j]=nums[i];
                nums[i]=temp;
            }
            }
        }

        return nums;

    }
    public static void main(String[] args){
        int[] arr={3,12,4,7,14,1,9};
        
            int[] sort =Selection(arr);

        
        for(int x: sort){
            System.out.println(x);
        }
    }


    
}

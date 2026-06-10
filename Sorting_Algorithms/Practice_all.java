package Sorting_Algorithms;

public class Practice_all {
    public static int[] bubble(int[] nums){
        for(int i=0;i<nums.length;i++){
            for(int j=0;j<nums.length-i-1;j++){
                if(nums[j]<nums[j+1]){

                    int temp=nums[j];
                    nums[j]=nums[j+1];
                    nums[j+1]=temp;
                }
            }
        }
        return nums;

    }



    public static int[] select(int[] nums){


        for(int i=0;i<nums.length;i++){
            for(int j=i+1;j<nums.length-i;j++){
                if(nums[i]<nums[j]){
                    int temp=nums[i];
                    nums[i]=nums[j];
                    nums[j]=temp;
                }
            }
        }
        return nums;
    }

    public static void main(String[] args){
        int[] arr={3,6,2,1,8,7,4,5,3,1};
        int[] sort_bub=bubble(arr);

        System.out.println("Bubble Sort: ");
        for(int x: sort_bub){
            System.out.print(x+",");
        }

        int[] sort_sel=select(arr);
        System.out.println("\nInsertion Sort: ");
        for(int x: sort_sel){
            System.out.print(x+",");
        }

        int[] sort_ins=insertion(arr);
        System.out.println("\nInsertion Sort: ");
        for(int x: sort_ins){
            System.out.print(x+",");
        }
    }
    
}

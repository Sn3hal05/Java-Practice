package Sorting_Algorithms;


import java.util.Arrays;
public class Insertion_sort {

    public static void insertionSort(int[] nums) {

        for(int i=1;i<nums.length;i++){
            int curr=nums[i];
            int prev=i-1;

            while(prev>=0 && nums[prev]>curr){
                nums[prev+1]=nums[prev];
                prev--;

            }
            nums[prev+1]=curr;

        }
       
    }

    public static void main(String[] args) {
        int arr[] = {5, 4, 1, 3, 2};

        for (int x : arr) {
            System.out.print(x + " ");
        }
        System.out.println("\n");

        Arrays.sort(arr,1,5);
        for (int x : arr) {
            System.out.print(x + " ");
        }
        System.out.println("Reverse Order\n");

        


        System.out.println("\n");

        insertionSort(arr);

        for (int x : arr) {
            System.out.print(x + " ");
        }
        
        
    }
}



// package Sorting_Algorithms;

// public class Insertion_sort {

//     public static int[] Insertion(int nums[]) {
        
//         for (int i = 0; i < nums.length-1; i++) {
//             int j = 1+i;
//             for (int x = i; x >= 0; x--) {
//                 if (nums[x] > nums[j]) {
//                     int temp = nums[x];
//                     nums[x] = nums[j];
//                     nums[j] = temp;
//                     j--;
//                 }

//             }

//         }

//         return nums;

//     }

//     public static void main(String[] args) {
//         int arr[] = { 5, 4, 1, 3, 2 };

//         int sort_arr[] = Insertion(arr);

//         for(int x: sort_arr){
//             System.out.println(x);

//         }
//     }

// }

package Arrays;

import java.util.*;

public class binarySearch {
    public static int binary(int[] nums,int key){
        int low=0;
        int high=nums.length-1;
        
        while(low<=high){
            int mid =(low+high)/2;
            if(key==nums[mid]) return mid;
        else if(key>nums[mid]){
            low=mid+1;        }
            else if(key<nums[mid]){
                high=mid-1;
            }
        }
            return -1;
    }
    public static void main(String[] args){
        Scanner sc =new Scanner(System.in);
        int n;
        System.out.println("enter the size of array: ");
        n=sc.nextInt();

        
        int numbers[]=new int[n];
        
        System.out.println("Enter the numbers:");
        for(int i=0;i<n;i++){
            numbers[i]=sc.nextInt();
        }
        System.out.println("enter the number to be searched ");
        int key=sc.nextInt();
        int result=binary(numbers,key);

        if(result==-1){
            System.out.println("Not Found");
        }
        else{
            System.out.println("Found at index: "+result);
        }

        


    }
    
}

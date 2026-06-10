package Arrays;

public class Max_sum_subarray {
    public static int maxSum(int[] nums){
        int max=Integer.MIN_VALUE;

        for(int i=0;i<nums.length;i++){
            for(int j=i;j<nums.length;j++){
                int sum=0;
                for(int k=i;k<=j;k++){
                    sum+=nums[k];
                }
                max=Math.max(max,sum);
            }
        }
        return max;
    }

    public static void main(String[] args){
        int arr[] ={1,-2,6,-1,3};
        
        System.out.println("the max subarray sum is : "+maxSum(arr));

    }
    
}

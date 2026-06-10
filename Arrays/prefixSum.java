package Arrays;

public class prefixSum {
    public static void PrefSumMax(int[] nums){
        int prefix[]=new int[nums.length];
        prefix[0]=nums[0];
        int max=Integer.MIN_VALUE;

        for(int i=1;i<prefix.length;i++){
            prefix[i]=prefix[i-1]+nums[i];
        }
        for(int i=0;i<prefix.length;i++){
            for(int j=i;j<nums.length;j++){
                max=Math.max(max,i==0?prefix[j]:prefix[j]-prefix[i-1]);
                
            }
        }
        System.out.println("The maximum subarray sum is: "+max);
    }
    public static void main(String[] args){
        int num[]={1,2,3,4,5,6};
        PrefSumMax(num);
    }
    
}

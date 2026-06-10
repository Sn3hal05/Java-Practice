package Arrays;
public class Reverse_Array{
    public static void main(String[] args){
        int nums[]={1,2,3,4,5,6,7};
        System.out.println("The array before Reversing");
        for(int x: nums){
            System.out.println(x);
        }
        int i=0;
        int j=nums.length-1;
        while(i<j){
            int temp=nums[i];
            nums[i]=nums[j];
            nums[j]=temp;
            i++;
            j--;
        }
        System.out.println("The array after Reversing");
        for(int x: nums){
            System.out.println(x);
        }

    }
}
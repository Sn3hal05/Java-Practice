package Arrays;
import java.util.*;

public class largest_Num{
    public static int largestNum(int arr[]){
        int max=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            if(max<arr[i])  max=arr[i];
        }
        return max;

    }
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        
        int n;
        System.out.println("Enter the size: ");
        n=sc.nextInt();
        int arr[] =new int[n];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("the largest number is:"+largestNum(arr));

    }
    
}

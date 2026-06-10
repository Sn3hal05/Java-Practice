package Arrays;
import java.util.Scanner;

public class linear_search {
    
    public static void linearSearch(int numbers[],int key){
        for(int i=0;i<numbers.length;i++){
            if(numbers[i]==key){
                System.out.println(numbers[i]+" found at "+i); 
            }
        }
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
        linearSearch(numbers,key);

    }
    
}

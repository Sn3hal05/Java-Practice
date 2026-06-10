package Arrays;
import java.util.Scanner;

public class basics {
    public static void main(String[] args){
        //INITIALIZALTION DECLARATION AND CREATION OF ARRAY 
        
        int[] arr=new int[10];
        arr[0]=1;
        arr[2]=5;

        String fruits[] =new String[10];

        int[] nums={1,2,3,4,5};

        fruits[0]="mango";
        fruits[1]="apple";
        fruits[2]="banana";
        for(int i=0;i<fruits.length;i++){
            System.out.println(fruits[i]);

        }
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]);

        }
        for(int i=0;i<nums.length;i++){
            System.out.println(nums[i]);

        
        }
        //TAKING INPUT FROM USER


        Scanner sc= new Scanner(System.in);
        String names[]=new String[10]; //Initialization

        for(int i=0;i<5;i++){
            names[i]=sc.nextLine(); //Taking input

        }
        for(int i=0;i<names.length;i++){
            System.out.println(names[i]);

        
        }
        


        


    }
  
  }
  
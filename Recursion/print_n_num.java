

public class print_n_num {

    public static void num_pr(int n){
        
        if(n==0) return;
        
        System.out.print(n+" ");  
        num_pr(n-1);
        
    }
    public static void num_inc(int n){
        
        if(n==0) return;
        num_pr(n-1);
        System.out.print(n+" ");  
        
    }

    public static int fact(int n){
        if(n==1) return 1;
        int fn=fact(n-1);
        int fac=n*fn;
        return fac;

    }


    public static int sum(int n){
        if(n==0) return 0;
        int sum=n+sum(n-1);
        return sum;

    }

    public static int fib(int n){
        if(n==0 || n==1) return n;

        int fib_num=fib(n-1)+fib(n-2);

        return fib_num;
    }

    public static boolean sort_arr(int[] arr,int i){
          if(i==arr.length-1){
            return true;

        }
        
        if(arr[i]>arr[i+1]){
            return false;
        }
      
        
        return sort_arr(arr,i+1);
    }

    public static int foccur(int[] arr,int target,int i){
        if(arr[i]==target){
            return i;
        }
        if(i==arr.length-1){
            return -1;
        }
        return foccur(arr,target,i+1);

    }

    public static void loccur(int[] arr,int target,int i){
        if(i==arr.length-1) return;
        loccur(arr,target,i+1);

        if(arr[i]==target){
            System.out.println(i);
        }

    }

    public static int pow(int x,int n){
        if(n==0) return 1;
        int pow=x*pow(x,n-1);

        return pow;

    }

    public static int optPow(int x, int n){
        if(n==0) return 1;
        int hpow=optPow(x,n/2);

        int pow=hpow*hpow;

        if(n%2!=0){
            pow=x*optPow(x,n/2);
            
        }
        return pow;
        
    }
    public static void main(String args[]){


        // num_pr(10);
        // num_inc(10);
        // System.out.println(fact(5));
        // System.out.println(sum(5));
        //  System.out.println(fib(25));

         int arr[]={1,2,3,5,4,5,3};

        //  System.out.println(sort_arr(arr,0));
        //  System.out.println(foccur(arr,4,0));
         loccur(arr,5,0);

         System.out.println(pow(5,4));
         System.out.println(optPow(100,4));

    }
    
}

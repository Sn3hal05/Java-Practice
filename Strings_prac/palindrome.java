package Strings_prac;

public class palindrome {
    

    public static boolean pal(String str){

        int j=str.length()-1;
        for(int i=0;i<str.length()/2;i++){
            if(str.charAt(i)!=str.charAt(j)){
                return false;
            }
            j--;


        }

        return true;
    }

    public static void main(String[] args){
        String str="vmadamv";

        if(pal(str)==false){
            System.out.println("It is not a Palindrome");
        }
        else{
            System.out.println("It is a Palindroome");
        }

    }
    
}

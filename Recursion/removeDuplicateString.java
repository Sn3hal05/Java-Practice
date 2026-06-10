import java.util.Scanner;
public class removeDuplicateString{
    public static void remduplicate(String str, StringBuilder newstr, int idx, boolean[] map){
        if(str.length()==idx) {
            System.out.println(newstr);
            return;
        }
        char curChar=str.charAt(idx);

        if(map[curChar-'a']==true){
            remduplicate(str,newstr,idx+1,map);
        }
        else{
            map[curChar-'a']=true;
            remduplicate(str, newstr.append(curChar), idx+1, map);
        }


        return ;

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your String: ");
        String str=sc.nextLine();

        remduplicate(str, new StringBuilder(""),0,new boolean[26]);

    }


}
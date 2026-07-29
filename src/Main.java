import java.util.*;

public class Main {
    public static void main(String[] args) {
        String s = "1001001000011";
        int n = s.length();
        int[]left = new int [n];
        char[]right = new char[n];
        int i=0,count=0;
        while(i<n){
            char ch = s.charAt(i);
            if(ch=='1'){
                left[i]=-1;
                count =0;
            }
            else{
                count++;
                left[i]=(count);
            }
            i++;
        }
        System.out.println(Arrays.toString(left));
    }
}

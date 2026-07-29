package DailyProblemLeetCode;

import java.util.Arrays;

public class Smallest_Palindromic_Rearrangement1 {
    public static void main(String[] args) {
        String s = "daccad";

        int n = s.length();
        if(n==1){
            System.out.println(s);
        }
        int mid = (s.length()/2)-1;
        String p1 = s.substring(0,mid+1);
        char[]arr = p1.toCharArray();
        Arrays.sort(arr);
        String p2 = s.substring(mid+1,n);
        char[]arr2  = p2.toCharArray();
        Arrays.sort(arr2);

        StringBuilder sb = new StringBuilder();
        for(int i=0;i<arr.length;i++){
            sb.append(arr[i]);
        }
        for(int i=arr2.length-1;i>=0;i--){
            sb.append(arr2[i]);
        }
        System.out.println(sb);
    }
}

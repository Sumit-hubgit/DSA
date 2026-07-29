package DailyProblemLeetCode;

import java.util.Arrays;

public class SmallestPalindromicRearrangementII {
    public static void main(String[] args) {
        String s = "aa";
        int n = s.length();
        int mid = n/2;
        int k=2;
        k=k%n;
        char[]arr = s.substring(0,mid).toCharArray();
        Arrays.sort(arr);
        StringBuilder first = new StringBuilder();
//        first.append(arr[k]);
        int i= arr.length-1;
        while(k-1>0 && i>=1){
            char temp = arr[i];
            arr[i]=arr[i-1];
            arr[i-1]=temp;
            i--;
            k--;
        }

        for(int j=0;j<arr.length;j++){
            first.append(arr[j]);
        }
        StringBuilder second= new StringBuilder();
        for (int j = first.length()-1; j >=0 ; j--) {
            second.append(first.charAt(j));
        }
        if(n%2!=0){
            first.append(s.charAt(mid));
        }

        first.append(second);
        System.out.println(first);
    }
}

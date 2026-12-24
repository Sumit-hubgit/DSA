package Recursion;

import java.util.ArrayList;
import java.util.List;

public class SubsetSum {
    public static void main(String[] args) {
        int[]arr = {2,3};
        ArrayList<Integer>list =new ArrayList<>();
        subset(arr,0,list,arr.length);
        System.out.println(list);
    }

    public static void subset(int[]arr, int csum, ArrayList<Integer>list,int n){
        if(n==0){
            return;
        }

        list.add(arr[n-1]+csum);
        subset(arr,csum+arr[n-1],list,n-1);
        subset(arr,csum,list,n-1);
    }
}

package Recursion;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class Subset2 {
    public static void main(String[] args) {
        int[]arr = {1,2,2};
        ArrayList<ArrayList>result = new ArrayList<>();
        ArrayList<Integer>list = new ArrayList<>();
        int i = arr.length;
        subset(arr,i,result,list);
        System.out.println(result);
    }

    public static  void subset(int[]arr, int i, ArrayList<ArrayList>result,ArrayList<Integer>list){
        if(i==0){
            ArrayList<Integer>list1 = new ArrayList<>(list);
            Collections.sort(list1);
            if(!result.contains(list1)) {
                result.add(new ArrayList(list));
            }
            return;
        }
        list.add(arr[i-1]);
        subset(arr, i-1, result, list);
        list.removeLast();
        subset(arr, i-1, result, list);
    }
}

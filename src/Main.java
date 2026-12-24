import java.util.*;

public class Main {
    static ArrayList<String>list = new ArrayList<>();
    Set<List<Integer>>t = new HashSet<>();
    public static void main(String[] args) {
        int[]arr = {1,2,3};
        ArrayList<Integer>list1 = new ArrayList<>();
        ArrayList<ArrayList<Integer>>result = new ArrayList<>();
        boolean[]flag = {false,false,false};
        int n = arr.length;
        permutation(arr,list1,result,n,flag);
//        int target=9;
//        Arrays.sort(arr);
//        int k=3;
//        combination(arr,n,k,list1,result,0,target);
        System.out.println(result);

    }
    public static void combination(int[]arr,int i,int k,List<Integer>list,List<List<Integer>>result,int sum,int target){
        if(sum==target && list.size()==k){
            result.add(new ArrayList<>(list));
            return;
        }
        if(i<0|| sum>target){
            return;
        }

        if(sum+arr[i]<=target){
            list.add(arr[i]);
//            combination(arr,i,list,result,sum+arr[i],target);
            combination(arr, i-1, k,list, result, sum+arr[i], target);
            list.removeLast();
        }
//        int temp = i-1;
//        while( temp>=0 && arr[temp]==arr[i] ){
//            temp--;
//        }
        combination(arr, i-1, k,list, result, sum, target);
    }

    public static void permutation(int[]arr,ArrayList<Integer>list,ArrayList<ArrayList<Integer>>result,int i,boolean[]flag){
        if(i==0){
            if(list.size()==arr.length){
                result.add(new ArrayList<>(list));
            }
            return;
        }

        for(int k=arr.length-1;k>=0;k--){

            if(flag[k]==false){
                list.add(arr[k]);
                flag[k]=true;
                permutation(arr, list, result, i-1, flag);
                list.removeLast();
                flag[k]=false;
            }
        }
    }
}

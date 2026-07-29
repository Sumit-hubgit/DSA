package StriverAtoZ;

import java.util.Arrays;

public class JumpGame {
    public static void main(String[] args) {
        int[]nums = {3,2,1,0,4};
        int n = nums.length;
        int[]dp = new int[n+1];
        Arrays.fill(dp,-1);
        System.out.println(jump(0,nums,dp));

    }
    public static boolean jump(int n,int[]nums,int[]dp){
        if(n>=nums.length-1){
            return true;
        }
        if(nums[n]==0){
            return false;
        }
        if(dp[n]==1){
            return true;
        }
        if(dp[n]==0){
            return false;
        }
        int limit = nums[n];
        for(int i=1;i<=limit;i++){
            if(jump(n+i,nums,dp)){
                dp[n]=1;
                return true;
            }
        }
        dp[n]=0;
        return false;
    }
}

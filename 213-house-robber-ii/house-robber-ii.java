// 
class Solution {
    // Recursion

    // public int rob(int[] nums) {
    //     int n=nums.length;
    //     if(n==1) return nums[0];
    //     int case1=amount(nums,0,n-1);
    //     int case2=amount(nums,1,n);
    //     return Math.max(case1,case2);
    // }
    // public int amount(int nums[], int idx,int n)
    // {
    
    //     if(idx>=n) return 0;
    //     int take=nums[idx]+amount(nums,idx+2,n);
    //     int skip=amount(nums,idx+1,n);
    //      return Math.max(take,skip);


         
    // }

// Memoisation
      public int rob(int[] nums) {
        int n=nums.length;
        if(n==1)return nums[0];
        int dp1[]=new int [n];
         int dp2[]=new int [n];
        Arrays.fill(dp1,-1);
          Arrays.fill(dp2,-1);
         if(n==1) return nums[0];
        int case1=amount(nums,0,n-1,dp1);
        int case2=amount(nums,1,n,dp2);
        return Math.max(case1,case2);
       
    }
    public int amount(int nums[], int idx,int n,int[]dp)
    {
        if(idx>=n) return 0;
         if(dp[idx]!=-1) return dp[idx];
        int take=nums[idx]+amount(nums,idx+2,n,dp);
        int skip=amount(nums,idx+1,n,dp);
         return dp[idx]=Math.max(take,skip);
    }






// TABULATION
    //  public int rob(int[] nums) {
    //          int n=nums.length;
    //          if(n==1)return nums[0];
    //          int dp[]=new int[n];
    //         dp[0]=nums[0];
    //         dp[1]=Math.max(nums[0],nums[1]);
    //         for(int i=2;i<n;i++)
    //         {
    //               dp[i]=Math.max(nums[i]+dp[i-2],dp[i-1]);
    //         }
    //         return Math.max(dp[n-1],dp[n-2]);

    //  }
}
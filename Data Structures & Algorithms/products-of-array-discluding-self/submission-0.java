class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n= nums.length;
        int premul[]=new int[n];
        int sufmul[]=new int[n];
        int ans[]=new int[n];
        premul[0]=1;
        sufmul[n-1]=1;
        for(int i=1;i<n;i++){
            premul[i]=premul[i-1]*nums[i-1];
        }
        for(int i=n-2;i>=0;i--){
            sufmul[i] = sufmul[i+1]*nums[i+1];
        }
        for(int i=0;i<n;i++){
            ans[i]=premul[i]*sufmul[i];
        }
        return ans;
    }
}  

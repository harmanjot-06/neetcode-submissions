class Solution {
    public int[] productExceptSelf(int[] nums) {
        
        int[] suffprod = new int[nums.length - 1];
        
        int prod = 1;

        for(int i=suffprod.length - 1; i>=0; i--){
            prod = prod * nums[i+1];
            suffprod[i] = prod;
        }

        int prefprod = 1;
        int[] ans = new int[nums.length];

        for(int i=0; i<nums.length-1; i++){

            ans[i] = prefprod * suffprod[i];
            prefprod = prefprod * nums[i];

        }
        ans[nums.length-1] = prefprod;
        return ans;
    }
}  

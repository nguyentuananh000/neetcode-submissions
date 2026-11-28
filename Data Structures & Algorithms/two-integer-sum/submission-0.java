class Solution {
    public int[] twoSum(int[] nums, int target) {
        int n = nums.length;
        int[] ans = new int[2];
        for(int i=0; i<n; i++){
            for(int j=0;j<n;j++){
                if(target==(nums[i]+nums[j]) && (i!=j)){
                    if(i<j){
                        ans[0] =i;
                        ans[1]=j;
                        break;
                    }else{
                        ans[0]=j;
                        ans[1]=i;
                        break;
                    }
                }
            }
        }
        return ans;
    }
}

class Solution {
    public int maxProduct(int[] nums) {
        int maximum = nums[0];
        int minimum = nums[0];
        int ans = nums[0];
        for(int i = 1;i<nums.length;i++){
            int num = nums[i];
            if(num < 0){
                int temp = maximum;
                maximum = minimum;
                minimum = temp;
            }
            maximum = Math.max(num,maximum * num);
            minimum = Math.min(num,minimum * num);

            ans = Math.max(ans,maximum);
        }
        return ans;
    }
}
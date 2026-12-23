class Solution {
    public int minimumOperations(int[] nums) {
        int c=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]!=0){
                c+=(nums[i]%3) < 3-(nums[i]%3)? (nums[i]%3) : 3-(nums[i]%3);
            }
        }
        return c;
    }
}
class Solution {
    public int averageValue(int[] nums) {
        int sum=0;int c=0;
        for(int num:nums){
            if(num%2==0 && num%3==0){
                sum+=num;
                c++;
            }
        }
        if(c==0){
            return c;
        }
        return sum/c;
    }
}
class Solution {
    public int findLengthOfLCIS(int[] nums) {
        int count=1;
        int temp=1;
        for(int i=1;i<nums.length;i++){
            if(nums[i]>nums[i-1]){
                temp++;
                count=Math.max(count,temp);
            }
            else  temp=1;
        }
        return count;
    }
}
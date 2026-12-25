class Solution {
    public int maxSubArray(int[] nums) {
        if(nums.length==1)return nums[0];
        int max=Integer.MIN_VALUE;
        int temp=0;
        int maximum=max;
        for(int i=0;i<nums.length;i++){
            maximum=Math.max(nums[i],maximum);
            if(nums[i]+temp<0)temp=0;
            else {
                temp+=nums[i];
                max=Math.max(temp,max);
            }
        }
        return (max<0 ?maximum:max) ;
    }
}
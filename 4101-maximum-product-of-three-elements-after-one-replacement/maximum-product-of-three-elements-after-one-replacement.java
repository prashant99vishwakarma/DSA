class Solution {
    public long maxProduct(int[] nums) {
        int max=Integer.MIN_VALUE;
        int secondmax=Integer.MIN_VALUE;

        for(int i=0;i<nums.length;i++){
            if(Math.abs(nums[i])>max){
                secondmax=max;
                max=Math.abs(nums[i]);
            }else if(Math.abs(nums[i])>secondmax){
                secondmax=Math.abs(nums[i]);
            }
        }
        return (long)max*secondmax*100000;
    }
}
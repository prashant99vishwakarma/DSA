class Solution {
    public int minimumAverageDifference(int[] nums) {
        long totalsum=0;

        for(int num:nums){
            totalsum+=num;
        }

        long leftsum=0;
        long mindiff=Long.MAX_VALUE;
        int ans=0;

        for(int i=0;i<nums.length;i++){
            leftsum+=nums[i];

            long leftavg=leftsum/(i+1);

            long rightavg=0;
            if (i < nums.length - 1) {
                long rightSum = totalsum - leftsum;
                rightavg = rightSum / (nums.length - i - 1);
            }

            long diff = Math.abs(leftavg-rightavg);

            if(diff<mindiff){
                mindiff=diff;
                ans=i;
            }
        }
        return ans;
    }
}
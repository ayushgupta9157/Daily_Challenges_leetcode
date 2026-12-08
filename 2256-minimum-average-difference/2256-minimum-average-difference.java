class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long min = Integer.MAX_VALUE;
        long sum1 = 0;
        long sum2 = 0;
        long count = 1;
        int ans=0;
        for(int i=0;i<n;i++){
            sum2 = sum2 + nums[i];
        }
        for(int i=0;i<n;i++){
            sum1=sum1+nums[i];
            sum2=sum2-nums[i];
            long leftAvg = sum1 / count;
            long rightAvg = (count == n) ? 0 : sum2 / (n-count);
            long diff = Math.abs(leftAvg-rightAvg);
            if(diff<min){
                min=diff;
                ans=i;
            }
            count++;
        }
        return ans;
    }
}
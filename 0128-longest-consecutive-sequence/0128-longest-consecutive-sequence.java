class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for(int i=0;i<nums.length;i++){
            set.add(nums[i]);
        }
        int count=1;
        int max=0;
        for(int a:set){
            if(!set.contains(a+1)){
            while(set.contains(a-1)){
                a=a-1;
                count++;
            }
            }
            max=Math.max(count,max);
            count=1;
        }
        return max;
    }
}
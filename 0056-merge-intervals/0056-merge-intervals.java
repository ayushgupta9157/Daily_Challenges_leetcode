class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals,(a,b)-> Integer.compare(a[0],b[0]));
        int[][] ans = new int[intervals.length][2];
        int k=0;
        ans[0]=intervals[0];
        for(int i=1;i<intervals.length;i++){
            int lastEnd = ans[k][1];
            int currentFirst = intervals[i][0];
            int currentEnd = intervals[i][1];
            if(lastEnd>=currentFirst){
                ans[k][1]=Math.max(lastEnd, currentEnd);
            }
            else{
                k++;
                ans[k][0]=currentFirst;
                ans[k][1]=currentEnd;   
            }
        }
        return Arrays.copyOf(ans,k+1);
    }
}
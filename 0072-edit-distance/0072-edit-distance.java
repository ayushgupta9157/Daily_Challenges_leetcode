class Solution {
    public int min(String word1,String word2,int i,int j,int[][] dp){
        if(i==0){
            return j;
        }
        if(j==0){
            return i;
        }
        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        if(word1.charAt(i-1)==word2.charAt(j-1)){
            return min(word1,word2,i-1,j-1,dp);
        }
       
        return dp[i][j]=1+ Math.min(min(word1,word2,i,j-1,dp),
        Math.min(min(word1,word2,i-1,j,dp),min(word1,word2,i-1,j-1,dp)));

    }
    public int minDistance(String word1, String word2) {
        int a = word1.length();
        int b = word2.length();
        int[][] dp = new int[a+1][b+1];
        for(int i=0;i<dp.length;i++){
            for(int j=0;j<dp[0].length;j++){
                dp[i][j]=-1;
            }
        }
        return min(word1,word2,a,b,dp);
    }
}
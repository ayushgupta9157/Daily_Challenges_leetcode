class Solution {
    public int numberOfMatches(int n) {
        int sum = 0;
        while(n>1){
            if(n%2==0){
                int a =n/2;
                n = n-a;
                sum=sum+a;
            }
            else{
                int b=(n-1)/2;
                n=n-b;
                sum=sum+b;
            }
        }
        return sum;
    }
}
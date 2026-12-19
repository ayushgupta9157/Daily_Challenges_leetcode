class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int k=0;
        for(int i=0;i<words.length;i++){
            String a =words[i];
            for(int j=0;j<a.length();j++){
                if(k == s.length() || a.charAt(j)!=s.charAt(k)){
                    return false;
                }
                k++;
            }
            if(k == s.length()) {
                return true;
            }
        }
        return false;
    }
}
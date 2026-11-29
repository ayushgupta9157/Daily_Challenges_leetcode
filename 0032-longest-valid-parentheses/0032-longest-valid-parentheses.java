class Solution {   
        public int longestValidParentheses(String s) {
        Stack<Integer> stack = new Stack<>();
        removeValidParenthese(s, stack);
        if(stack.isEmpty()){
           return s.length();
        }
        ArrayList<Integer> arr = new ArrayList<>();
        formArrayOfInvalidIndexes(arr, stack, s);
        int max=0;
        for(int i=1;i<arr.size();i++){
             int prev = arr.get(i-1);
             max = Math.max(max,arr.get(i) - prev-1);
        }
    return max;
    }
    public void removeValidParenthese(String s, Stack<Integer> stack) {
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(ch=='(') {
                stack.push(i);
            } else {
                if(stack.isEmpty() || s.charAt(stack.peek())==')') {
                    stack.push(i);
                } else {
                    stack.pop();
                }
            }
        }
    }
    public void formArrayOfInvalidIndexes(ArrayList<Integer> arr, Stack<Integer> stack, String s) {
        arr.add(0,s.length());
        while(!stack.isEmpty()){
            arr.add(0,stack.pop());
        }
        arr.add(0,-1);
    }
}
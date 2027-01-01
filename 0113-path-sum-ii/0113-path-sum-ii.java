class Solution {
    public void dfs(TreeNode root,int targetSum,List<List<Integer>> ans,List<Integer> list,int sum){
        if(root==null){
            return ;
        }
        sum=sum+root.val;
        list.add(root.val);
        if(sum==targetSum && root.left==null && root.right==null){
            ans.add(new ArrayList<>(list));
        }
        dfs(root.left,targetSum,ans,list,sum);
        dfs(root.right,targetSum,ans,list,sum);
        list.remove(list.size()-1);
    }
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        dfs(root,targetSum,ans,list,0);
        return ans;
    }
}
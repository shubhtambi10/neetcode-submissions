class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        backtrack(sb, 0, 0, n, result);
        return result;
    }
    public void backtrack (StringBuilder sb, int open, int closed, int n, List<String> result){            
        if(sb.length() == 2*n){
            result.add(sb.toString());
            return; 
        }
        if(open < n){
            sb.append('(');
            backtrack(sb, open+1, closed,n , result);
            sb.deleteCharAt(sb.length()-1);
        }
        if(closed < open){
            sb.append(')');
            backtrack(sb, open, closed + 1, n , result);
            sb.deleteCharAt(sb.length() - 1);
        }
    }
}

class Solution {
    public List<String> generateParenthesis(int n) {
        //StringBuilder sb = new StringBuidler();
        ArrayList<String> ansList = new ArrayList<>();
        backtrack(ansList, new StringBuilder(), 0, 0, n);
        return ansList;
    }
    public void backtrack(ArrayList<String> ansList,StringBuilder current, int open, int closed, int n){
        if(current.length() == 2*n){
            ansList.add(current.toString());
            return;
        }

        if(open < n){
            current.append('(');
            backtrack(ansList, current, open+1, closed, n);
            current.deleteCharAt(current.length()-1);
        }

        if(closed < open){
            current.append(')');
            backtrack(ansList, current, open, closed+1, n);
            current.deleteCharAt(current.length()-1);
        }
        
    }
}

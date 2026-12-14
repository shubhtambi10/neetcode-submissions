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

    //create a arraylist of string for storing result.
    // create a recursive method backtrack(arrayList, stringbuilder, start, end, n) for creating and pruning the string
    // return the result

    // In the recursive method (arrayList, stringBuilder, start, end, n)
    /*
        if(stringBuilder.toString().length() == 2*n){
            arrayList.add(stringbuilder.toString())
            return;
        }

        if(start < n){
            StringBuilder.append('(');
            backtrack(arrayList, stringBuilder.toStirng, start+1, end, n);
            stringBuilder.deleteCharAt(stringBuilder.length()-1);
        }

        if(close < open){
            StringBuilder.append(')');
            backtrack(arrayList, stringBuilder.toStirng, start, end+1, n);
            stringBuilder.deleteCharAt(stringBuilder.length()-1);
        }
    */












}

class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> result = new ArrayList<>();        
        backtrack(s, new ArrayList<>(), 0, result);
        return result;
    }
    public void backtrack(String s, List<String> currentList, int start, List<List<String>> result){
        if(start == s.length()){
            result.add(new ArrayList(currentList));
            return;
        }
        for(int end = start; end < s.length(); end++){
            if(isValidPalindrome(s, start, end)){
                currentList.add(s.substring(start, end+1));
                backtrack(s, currentList, end+1, result);
                currentList.remove(currentList.size()-1);
            }
        }
    }

    public boolean isValidPalindrome(String s, int left, int right){ ///adda, aba
        while(left<= right){
            if(s.charAt(left++) != s.charAt(right--)){
                return false;
            }            
        }
        return true;
    }
}

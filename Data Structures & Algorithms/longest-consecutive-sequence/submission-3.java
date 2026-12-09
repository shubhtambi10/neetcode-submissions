class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> numSet = new HashSet<>();        
        for(int i : nums){
            numSet.add(i);
        }
        int maxSeq = 0;        
        for(int num : numSet){
            if(!numSet.contains(num-1)){                
                int end = num+1;
                while(numSet.contains(end)){
                    end++;
                }
                maxSeq = Math.max(maxSeq, (end-num));
            } 
        }
        return maxSeq;
    }
}

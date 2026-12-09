class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> numSet = new HashSet<>();        
        for(int i : nums){
            numSet.add(i);
        }
        int maxSeq = 0;
        //int currSeq = 0;
        int start = 0;
        int end = 0;
        for(int num : numSet){
            if(!numSet.contains(num-1)){
                start = num;
                end = num+1;
                while(numSet.contains(end)){
                    end++;
                }
                maxSeq = Math.max(maxSeq, (end-start));
            } 
        }
        return maxSeq;
    }
}

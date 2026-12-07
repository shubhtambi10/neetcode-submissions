class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> freqMap = new HashMap<>();
        int[] ans = new int[k];
        for(int i : nums){
            freqMap.put(i, freqMap.getOrDefault(i,0)+1);
        }
        PriorityQueue<Map.Entry<Integer, Integer>> pq = new PriorityQueue<>((a,b) -> a.getValue() - b.getValue());
        
        for(Map.Entry<Integer, Integer> e : freqMap.entrySet()){            
            pq.offer(e);
            if(pq.size() > k){
                pq.poll();
            }            
        }
        
        for(int i = 0; i< k ;i++){
            ans[i] = pq.poll().getKey();
        }

        return ans;
    }
}

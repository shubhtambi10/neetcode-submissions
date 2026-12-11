class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        int[] results = new int[n];
        Deque <Integer> stack = new ArrayDeque<Integer>();
        Arrays.fill(results,0);
        for(int i = 0; i< n;i++){
            while(!stack.isEmpty() && (temperatures[i] > temperatures[stack.peek()])){
                int resolvedIndex = stack.pop();
                results[resolvedIndex] = i - resolvedIndex;
            }
            stack.push(i);
        }
        return results;
    }
}

class MinStack {
    private Deque<Integer> minQueue;
    private Deque<Integer> preQueue;
    public MinStack() {
        preQueue = new ArrayDeque();
        minQueue = new ArrayDeque();
    }
    
    public void push(int val) {
        preQueue.offerFirst(Integer.valueOf(val));
        if(minQueue.isEmpty()) minQueue.offerFirst(Integer.valueOf(val));
        else{
            minQueue.offerFirst(Integer.valueOf(Math.min(minQueue.peek(), val)));
        }
    }
    
    public void pop() {
        preQueue.pollFirst();
        minQueue.pollFirst();
    }
    
    public int top() {
        return preQueue.peek();
    }
    
    public int getMin() {
        if (!minQueue.isEmpty() && minQueue != null)
        {
            return minQueue.peek();
        }else return 0;
    }
}

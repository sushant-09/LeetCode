class MedianFinder {
    private PriorityQueue<Integer> left, right;
    public MedianFinder() {
        left = new PriorityQueue<>((a,b)->Integer.compare(b,a));
        right = new PriorityQueue<>();
    }
    
    public void addNum(int num) {
        right.offer(num);
        left.offer(right.poll());
        if(left.size() > right.size()+1){
            right.offer(left.poll());
        }
    }
    
    public double findMedian() {
        if(left.size()>right.size()){
            return left.peek();
        }
        return (left.peek() + right.peek())/2.0;
    }
}

/**
 * Your MedianFinder object will be instantiated and called as such:
 * MedianFinder obj = new MedianFinder();
 * obj.addNum(num);
 * double param_2 = obj.findMedian();
 */
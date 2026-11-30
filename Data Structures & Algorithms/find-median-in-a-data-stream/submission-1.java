class MedianFinder {
    // max heap for lower half
    // min heap for larger half

    private PriorityQueue<Integer> lowerHalf;
    private PriorityQueue<Integer> largerHalf;

    public MedianFinder() {
        this.lowerHalf = new PriorityQueue<>((a, b) -> b - a);
        this.largerHalf = new PriorityQueue<>();
    }
    
    public void addNum(int num) {
        if (this.lowerHalf.isEmpty() && this.largerHalf.isEmpty()) {
            this.lowerHalf.add(num);
        } else if (!this.lowerHalf.isEmpty() && this.lowerHalf.peek() < num) {
            this.largerHalf.add(num);
        } else {
            this.lowerHalf.add(num);
        }
        rebalance();
    }

    private void rebalance() {
        int totalSize = this.lowerHalf.size() + this.largerHalf.size();
        while (this.lowerHalf.size() > totalSize / 2) {
            this.largerHalf.add(this.lowerHalf.remove());
        }
        while (this.largerHalf.size() > totalSize / 2) {
            this.lowerHalf.add(this.largerHalf.remove());
        }
    }
    
    public double findMedian() {
        int totalSize = this.lowerHalf.size() + this.largerHalf.size();
        if (totalSize % 2 == 0) {
            return ((double) this.lowerHalf.peek() + this.largerHalf.peek()) / 2;
        } else if (this.lowerHalf.size() > this.largerHalf.size()) {
            return this.lowerHalf.peek();
        } else {
            return this.largerHalf.peek();
        }
    }
}

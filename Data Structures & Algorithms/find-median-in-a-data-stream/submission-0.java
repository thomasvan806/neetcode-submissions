class MedianFinder {
    // use underlying arraylist
    // add elements via insertion-sort style
    // O(n) insert, O(1) findMedian

    private List<Integer> elements;

    public MedianFinder() {
        this.elements = new ArrayList<>();
    }
    
    public void addNum(int num) {
        if (this.elements.isEmpty()) {
            this.elements.add(num);
        } else {
            int i = 0;
            while (i < this.elements.size() && this.elements.get(i) < num) {
                i ++;
            }

            this.elements.add(i, num);
        }
    }
    
    public double findMedian() {
        return this.elements.size() % 2 == 0 ? ((double) this.elements.get(this.elements.size() / 2) + this.elements.get(this.elements.size() / 2 - 1)) / 2 : this.elements.get(this.elements.size() / 2);
    }
}

class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> queue = new PriorityQueue<>(Collections.reverseOrder());
        Arrays.sort(stones);
        for (int stone : stones) {
            queue.add(stone);
        }
        while (queue.size() > 1) {
            int first = queue.poll();
            int second = queue.poll();
            if (first != second) {
                queue.offer(first - second);
            }
        }
        return queue.peek() != null ? queue.peek() : 0;
    }
}

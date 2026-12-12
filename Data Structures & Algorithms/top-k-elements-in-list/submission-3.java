class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        final Queue<Map.Entry<Integer, Integer>> heap = new PriorityQueue<>(k,
            (Map.Entry<Integer, Integer> a,
                Map.Entry<Integer, Integer> b) -> Integer.compare(a.getValue(), b.getValue()));
        final Map<Integer, Integer> freqMap = new HashMap<>();
        for (final int num : nums) {
            freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
        }
        for (final Map.Entry<Integer, Integer> freq : freqMap.entrySet()) {
            heap.offer(freq);
            if (heap.size() > k) {
                heap.poll();
            }
        }

        final int[] tops = new int[k];
        while (!heap.isEmpty()) {
            tops[--k] = heap.poll().getKey();
        }
        return tops;
    }
}

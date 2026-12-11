class Solution {
    public double[] medianSlidingWindow(int[] nums, int k) {
        PriorityQueue<Integer> left = new PriorityQueue<>(Collections.reverseOrder());
        PriorityQueue<Integer> right = new PriorityQueue<>();
        Map<Integer, Integer> delayed = new HashMap<>();
        int leftSize = 0;
        int rightSize = 0;
        for (int i = 0; i < k; i++) {
            left.offer(nums[i]);
            leftSize++;
        }
        for (int i = 0; i < k / 2; i++) {
            right.offer(left.poll());
            leftSize--;
            rightSize++;
        }
        double[] ans = new double[nums.length - k + 1];
        ans[0] = getMedian(left, right, leftSize, rightSize, k);
        for (int i = k; i < nums.length; i++) {
            int add = nums[i];
            int rem = nums[i - k];
            delayed.put(rem, delayed.getOrDefault(rem, 0) + 1);
            if (!left.isEmpty() && rem <= left.peek()) {
                leftSize--;
                if (rem == left.peek()) {
                    prune(left, delayed);
                }
            } else {
                rightSize--;
                if (!right.isEmpty() && rem == right.peek()) {
                    prune(right, delayed);
                }
            }
            if (!left.isEmpty() && add <= left.peek()) {
                left.offer(add);
                leftSize++;
            } else {
                right.offer(add);
                rightSize++;
            }
            if (leftSize > rightSize + 1) {
                right.offer(left.poll());
                leftSize--;
                rightSize++;
                prune(left, delayed);
            } else if (leftSize < rightSize) {
                left.offer(right.poll());
                rightSize--;
                leftSize++;
                prune(right, delayed);
            }
            ans[i - k + 1] = getMedian(left, right, leftSize, rightSize, k);
        }
        return ans;
    }

    private double getMedian(PriorityQueue<Integer> left, PriorityQueue<Integer> right, int leftSize, int rightSize, int k) {
        if (k % 2 == 1) {
            return (double) left.peek();
        }
        return ((double) left.peek() + (double) right.peek()) / 2.0;
    }

    private void prune(PriorityQueue<Integer> heap, Map<Integer, Integer> delayed) {
        while (!heap.isEmpty()) {
            int num = heap.peek();
            if (delayed.containsKey(num)) {
                delayed.put(num, delayed.get(num) - 1);
                if (delayed.get(num) == 0) {
                    delayed.remove(num);
                }
                heap.poll();
            } else {
                break;
            }
        }
    }
}
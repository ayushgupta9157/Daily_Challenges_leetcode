class Solution {
    class Pair {
        int index, value;

        Pair(int index, int value) {
            this.index = index;
            this.value = value;
        }
    }

    public boolean containsNearbyDuplicate(int[] nums, int k) {
        PriorityQueue<Pair> pq = new PriorityQueue<>(
            (a, b) -> {
                int c = Integer.compare(a.value, b.value);
                if (c == 0)
                    return Integer.compare(a.index, b.index);
                return c;
            }
        );

        for (int i = 0; i < nums.length; i++) {
            pq.add(new Pair(i, nums[i]));
        }

        Pair prev = null;

        while (!pq.isEmpty()) {
            Pair curr = pq.poll();

            if (prev != null && prev.value == curr.value) {
                if (Math.abs(prev.index - curr.index) <= k)
                    return true;
            }

            prev = curr;
        }

        return false;
    }
}
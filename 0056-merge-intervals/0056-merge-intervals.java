class Solution {
    public int[][] merge(int[][] intervals) {
        int n = intervals.length;
        if (n == 1 || n == 0)
            return intervals;
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
        for (int row[] : intervals) {
            pq.offer(row);
        }
        ArrayList<int[]> list = new ArrayList<>();

        while (!pq.isEmpty()) {
            int curr[] = pq.poll();

            if (pq.isEmpty()) {
                list.add(curr);
                break;
            }

            int next[] = pq.peek();

            if (curr[1] >= next[0]) {
                pq.poll();
                pq.offer(new int[] { curr[0], Math.max(curr[1], next[1]) });
            } else {
                list.add(curr);
            }
        }

        int res[][] = new int[list.size()][2];

        for (int i = 0; i < list.size(); i++) {
            res[i] = list.get(i);
        }

        return res;
    }
}
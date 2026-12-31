class Solution {
    public int leastInterval(char[] tasks, int n) {
        // good one
        // Always start with max element
        // insert all into max heap
        // poll from PQ for scheduled task. anything in PQ means its sceduled
        // Q is there for wiating persiod
        // periodically poll from Q and push to PQ to schedule

        int[] freq = new int[26];
        PriorityQueue<int[]> pq =
            new PriorityQueue<>((a, b) -> Integer.compare(b[0], a[0])); // maxheap
        Queue<int[]> q = new LinkedList<>();
        for (char task : tasks) {
            freq[task - 'A']++; // count frequency of each element
        }
        // sort so put all the frequncy into PQ.
        // {n,0}-> frquency and time
        for (int i = 0; i < freq.length; i++) {
            if (freq[i] > 0) {
                pq.offer(new int[] {freq[i], 0});
            }
        }
        int currentTime = 0;
        while (!pq.isEmpty() || !q.isEmpty()) {
            currentTime++;
            if (!pq.isEmpty()) {
                int taskFreq[] = pq.poll(); // one task completed // {3,0}
                taskFreq[0]--;

                if (taskFreq[0] > 0) {
                    int nextExecutionTime = currentTime + n;
                    q.offer(new int[] {taskFreq[0], nextExecutionTime});
                }
            }

            if (!q.isEmpty()) {
                int[] schedule = q.peek();
                if (schedule[1] == currentTime) {
                    pq.offer(schedule);
                    q.poll();
                }
            }
        }

        return currentTime;
    }
}

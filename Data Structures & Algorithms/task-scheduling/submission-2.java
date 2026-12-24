class Solution {
    public int leastInterval(char[] tasks, int n) {
        // count frequency of each character
        int[] freq = new int[26];
        for (Character task : tasks) {
            int index = task - 'A';
            freq[index]++;
        }
        // create max Heap:
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(b[0], a[0]));
        // Also Need Queue to maintain cool down
        Queue<int[]> q = new LinkedList<>();
        // need a time to calculate when other tasks picked
        int currentTime = 0;
        // putting task into Max Heap
        for (int i = 0; i < freq.length; i++) {
            if (freq[i] > 0) {
                pq.offer(new int[] {freq[i], 0});
            }
            // System.out.println("PQ Size: " + pq.size());
        }

        while (!pq.isEmpty() || !q.isEmpty()) {
            //System.out.println("Is PQ empty: " + pq.isEmpty());
            currentTime++;
           // System.out.println("currentTime" + currentTime);
            if (!pq.isEmpty()) {
                int taskFreq[] = pq.poll(); // [3,0]
                //System.out.println("taskFreq of PQ");
                //System.out.println(Arrays.toString(taskFreq));
                taskFreq[0]--;
                if (taskFreq[0] > 0) {
                    int nextExecutionTime = currentTime + n;
                    //System.out.println("nextExecutionTime " + nextExecutionTime);
                    q.offer(new int[] {taskFreq[0], nextExecutionTime});
                }
            }

            if (!q.isEmpty() && q.peek()[1] == currentTime) {
                // poll from Q to schedule the task ie push to pq
                int[] task = q.poll();
                //System.out.println("taskFreq of Q");
                //System.out.println(Arrays.toString(task));
                pq.offer(task);
                //System.out.println("Is Q empty: " + q.isEmpty());
            }
        }
        return currentTime;
    }
}
class Solution {
    public int[] getOrder(int[][] tasks) {
        // similar to taskSchedular

        // 1. Waiting room: store [enqueueTime, processingTime, originalIndex]Z
        // we need 3 columns beuse if we sort directly then we will loose track of index
        int allTask[][] = new int[tasks.length][3];

        // index map of for each task
        for (int i = 0; i < tasks.length; i++) {
            allTask[i] = new int[] {tasks[i][0], tasks[i][1], i};
        }
        // sort it on enqueedTime
        Arrays.sort(allTask, (a, b) -> Integer.compare(a[0], b[0]));
        // op: [ {1,4,0},{2,1,2},{3,3,1}]
        //  as per problem Tie breaker
        //  if its idle and lets say both have same enqued time then it will pick the shortest
        //  processing time and if even shortest processing time is same then take index precedence

        // min Heap
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> a[1] != b[1] ? Integer.compare(a[1], b[1]) : Integer.compare(a[2], b[2]));

        int taskIdx = 0;
        int currentTime = 0;
        int res[] = new int[tasks.length];
        int resIdx = 0;
        while (!pq.isEmpty() || taskIdx < tasks.length) {
            // Idle condition since pq is Empty &&
            // currentTime < allTask[taskIdx][0] this conidtion tells that if cpu is idle then assign the current enqued time
            if (pq.isEmpty() && currentTime < allTask[taskIdx][0]) {
                currentTime = allTask[taskIdx][0];
            }
            // this tells wether to schedule task
            while (taskIdx < tasks.length && allTask[taskIdx][0] <= currentTime) {
                pq.offer(allTask[taskIdx]);
                taskIdx++;
            }
            // procees Task from Pq
            int[] processTask = pq.poll();
            res[resIdx++] = processTask[2];
            currentTime += processTask[1]; // Jump time forward by processingTime
        }

        return res;
    }
}
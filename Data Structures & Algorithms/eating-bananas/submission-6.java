class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        // Naive approach
        //  start with a rate lets say k=1
        //  koko will eat 1 banana per hour iterate all pile and compute totaltime
        //  check total time against h wether koko fininshd eating all bananas
        //  repeat this for all the piles 
        // all TC wont pass it bruteforce
        

        int speed = 1;
        while (true) {
            long totalTime = 0;
            for (Integer pile : piles) {
                // compute total time at 1 banana per hour
                totalTime += (long) Math.ceil((double) pile / speed);
            }
            if (totalTime <= h) {
                return speed;
            }
            speed++;
        }
    }
}

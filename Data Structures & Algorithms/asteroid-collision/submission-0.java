class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        // simple 
        Stack<Integer> stack = new Stack();
        for(int a: asteroids){
            while(!stack.isEmpty() && a<0 && stack.peek()>0 ){
                int diff  = a+stack.peek();
                if(diff<0){
                    //opposite asteroid is bigger;
                    // current asteroid is destroyed
                    stack.pop();
                }
                else if(diff>0){
                    // cuurent asteroid is bigger
                    // opposite asteroid destroid
                    a=0;
                }
                else{
                    // both same both destroyed
                    a=0;
                    stack.pop();
                }
            }

            if(a!=0) stack.add(a);
        }
        return stack.stream().mapToInt(i->i).toArray();
    }
}
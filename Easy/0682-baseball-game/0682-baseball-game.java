class Solution {
    public int calPoints(String[] operations) {
        Deque<Integer> stack = new ArrayDeque<>();

        for(int i=0;i<operations.length;i++){
            if(operations[i].equals("C")){
                if(!stack.isEmpty()) stack.pop();
            }
            else if(operations[i].equals("D")){
                int numb = stack.peek();
                stack.push(numb * 2);
            }
            else if(operations[i].equals("+")){
                int numb1 = stack.peek();
                stack.pop();
                int numb2 = stack.peek();
                stack.push(numb1);
                stack.push(numb1+numb2);
            }
            else{
                stack.push(Integer.valueOf(operations[i]));
            }
        }
        int totalSum = 0;
        for(Integer s:stack){
            totalSum += s;
        }
        return totalSum;
    }
}
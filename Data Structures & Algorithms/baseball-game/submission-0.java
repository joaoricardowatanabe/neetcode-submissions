class Solution {
    public int calPoints(String[] operations) {

        int result = 0;

        Stack<Integer> score = new Stack<>();

        for (int i = 0; i < operations.length; i++){

            String currentOp = operations[i];

            if(currentOp.equals("+")){
                int topScore = score.pop();
                int previousScore = score.peek();
                score.push(topScore);
                score.push(topScore + previousScore);
            } else if(currentOp.equals("D")){
                int d = score.peek();
                int newScore =  2 * d;
                score.push(newScore);
            } else if(currentOp.equals("C")){
                score.pop();
            } else {
                int value = Integer.parseInt(currentOp);
                score.push(value);
            }
        }

        while (!score.isEmpty()){
            result += score.pop();
        }

        return result;

    }
}
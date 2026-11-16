class MinStack {
    Stack <Integer> stk;
    Stack <Integer> minStk;
    public MinStack() {
        stk=new Stack<>();
        minStk=new Stack<>();
    }
    
    public void push(int val) {
        if(minStk.size()==0 || minStk.peek()>=val){
            minStk.push(val);
        }
        stk.push(val);
    }
    
    public void pop() {
        if(minStk.size()>0 && stk.peek().equals(minStk.peek())){
            minStk.pop();
        }
        if(stk.size()>0) stk.pop();
    }
    
    public int top() {
        return stk.peek();
    }
    
    public int getMin() {
        return minStk.peek();
    }
}

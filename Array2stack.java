//implementation of stack using array
class Array2stack{
    private int[]arr;
    private int top;
    private int capacity;
    public Array2stack(int size){
        arr=new int[size];
        capacity=size;
        top=-1;
    }
    public void push(int x){
        if(overflow()){
            System.out.println("Stack overflow");
            return;
            
        }
        top+=1;
        arr[top]=x;
    }
    public int pop(){
        if(isEmpty()){
            System.out.println("Stack is empty");
            return -1;
        }

        return arr[top--];
    }
    public int peek(){
        if(isEmpty()){
            System.out.print("Stack is empty");
            return -1;//since we know that stack is empty so we return -1 there is no need to go to next line
        }
        return arr[top];
    }
    public boolean isEmpty(){
        if(top==-1){
            return true;
        }
        return false;
    }
    public boolean overflow(){
        return top==capacity-1;
    }
    public int size(){
        return top+1;
    }
    public static void main(String[] args){
        Array2stack st=new Array2stack(3);
        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
        System.out.println(st.peek());
        System.out.println(st.pop());
        System.out.println(st.peek());
        System.out.println(st.size());
    }
}
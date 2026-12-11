public class Array2Queue{
    private int[] arr;
    private int start;
    private int end;
    private int MaXcapacity;
    private int currsize;
    public Array2Queue(int size){
        arr=new int[size];
        start=-1;
        end=-1;
        MaXcapacity=size;
        currsize=0;
    }
    public void offer(int x){
        if(isFull()){
            System.out.println("Queue overflow");
            return;
        }
        end=(end+1) % MaXcapacity;
        currsize+=1;
        arr[end]=x;

    }
    public int poll(){
        if(isEmpty()){
            System.out.println("Queue underflow");
            return -1;
        }
        currsize-=1;
        start=(start+1)%MaXcapacity;
        return arr[start];
        
    }
    public int frontPeek(){
        return isEmpty()?-1:arr[(start+1) % MaXcapacity];
    }
    public int rearPeek(){
        return isEmpty()?-1:arr[end];
    }
    public boolean isFull(){
        if(currsize==MaXcapacity){
            return true;
        }
        return false;
    }
    public boolean isEmpty(){
        return currsize==0;
    }
    public int size()
    {
        return currsize;
    }
    
    public static void main(String[] args){
        Array2Queue q=new Array2Queue(4);
        q.offer(10);
        q.offer(20);
        q.offer(30);
        q.offer(40);
        q.offer(50);
        System.out.println(q.poll());
        System.out.println(q.poll());
        System.out.println(q.frontPeek());
        System.out.println(q.size());
        q.offer(60);
        System.out.print(q.size());
    }
}
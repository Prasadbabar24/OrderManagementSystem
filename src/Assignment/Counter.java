package Assignment;

public class Counter{
    private int count;

    public Counter(int count){
        this.count=count;
    }

    public synchronized void incvalue(int offset){
        count +=offset;
    }

    public synchronized int getvalue(){
        return count;
    }

    public synchronized void decvalue(int offset){
        count -=offset;
    }
    
}

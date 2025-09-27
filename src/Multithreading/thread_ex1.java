package Multithreading;

class mythread extends Thread{
    @Override
    public void run() {
        //running state
        System.out.println("RUNNING");

        try{

            for (int i = 0; i < 5; i++) {
                Thread.sleep(1000);
                System.out.println(i);
            }
        } catch (InterruptedException e) {
        }
    }
}

public class thread_ex1 {
    public static void main(String[] args) throws InterruptedException {

        mythread mythread1=new mythread();
        System.out.println("NEw state");
        System.out.println(mythread1.getState());

        // runnable state
        System.out.println("Runnable state");
        mythread1.start();
        System.out.println(mythread1.getState());

        // time waited state

        System.out.println("time waited state");
        Thread.sleep(2000);
        System.out.println(mythread1.getState());

        //terminated
        System.out.println("terminate state");
        mythread1.join();
        System.out.println(mythread1.getState());



    }
}

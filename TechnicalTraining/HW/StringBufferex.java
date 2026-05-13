package HW;
import java.util.*;
class Transactions{
    static StringBuffer log=new StringBuffer();
    public static synchronized void addlogs(String entry){
        log.append(entry).append("\n");
    }
    public static String getlog(){
        return log.toString();
    }
}
public class StringBufferex {
    public static void main(String[] args) throws Exception{
        Runnable task=() -> {
            for(int i=1;i<=3;i++){
                Transactions.addlogs(Thread.currentThread().getName()+"added Transaction"+i);
            }
        };
        Thread t1=new Thread(task,"Thread-1");
        Thread t2=new Thread(task,"Thread-2");
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println("Transaction log");
        System.out.println(Transactions.getlog());
    }
    
}

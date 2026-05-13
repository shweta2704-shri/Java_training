package function;
interface data{
    void call();
}

public class interfaceEx {
    public static void main(String[] args) {
       data d1=new data2();
       d1.call();
    } 
    }
    class data2 implements data{
        public void call(){
            System.out.println("This is a call method");
        }
    }

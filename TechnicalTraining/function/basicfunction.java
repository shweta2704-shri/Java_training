package function;

public class basicfunction {
     static int add(int a,int b){
       return a+b;
    }
    void sub(){
        int a=5,b=7;
        System.out.println("Subtraction="+(a-b));
    }
    void modulus(){
        int a= 5, b=7;
        System.out.println("Modulus="+(a%b));
    }
public static void main(String[] args){
    System.out.println("Addition=" + add(5,8));
    basicfunction obj=new basicfunction();
    obj.sub();
    obj.modulus();
}
}


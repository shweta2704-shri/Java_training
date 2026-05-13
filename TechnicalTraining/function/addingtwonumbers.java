package function;
interface add{
    int sum(int a,int b);
}
interface greet{
    String gret();
}
interface findsquare{
    int square(int a);
}
interface evenodd{
    String num(int a);
}
interface concatenate{
    String str(String a,String b);
}
public class addingtwonumbers {

    public static void main(String[] args) {
     add a1=(a,b)->a+b;
    greet g1 =() -> "Hello";
    System.out.println(g1.gret());
     System.out.println(a1.sum(3,5));  
     findsquare s1= (a) -> a*a;
     System.out.println( "Square=" + s1.square(5));
     //even odd
     evenodd e1=(a)->(a%2==0)?"Even":"odd";
     System.out.println(e1.num(2));

     //join string
concatenate a2=(a ,b) ->a+b;
System.out.println(a2.str("Hello Everyone!!!","My name is Shweta Shrivastava"));

    }
    
}
//lambda without para
package function;
import java.util.*;
import java.util.function.*;
import java.util.function.Predicate;
class MyStream<T>{
    List<T> data;
    MyStream(List<T> d){
        data =d;
    }
   MyStream<T> filter(Predicate<T> p){
    List<T> result=new ArrayList<>();
    for(T val:data){
        if(p.test(val)){
            result.add(val);
        }
        
    }return new MyStream<>(result);
}
<R> MyStream<R> map(Function<T,R> f){
List<R> result=new ArrayList<>();
for(T val:data){
    result.add(val);
    
}return new MyStream(result);
}
void forEach(Consumer<T> c){
    for(T val:data){
        c.accept(val);
    }
}
public class task7lamda {
public static void main(String[] args){
    MyStream<Integer> s1=new MyStream<>(List.of(2,3,4,5,6));
    s1.filter(n->n%2==0)
    .map(n->n*n)
    .forEach(System.out::println);

}

}
}

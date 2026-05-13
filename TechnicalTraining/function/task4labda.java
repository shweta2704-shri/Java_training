package function;
import java.util.function.Consumer;
class Event{
    private Consumer <String> callback;
    public void Action(Consumer<String> c){
        this.callback=c;
    }    
    public void trigger(String message){
        if(callback!=null){
            callback.accept(message);
        }
    } 
}
public class task4labda {
    public static void main(String[] args) {
        Event click=new Event();
        Event hover=new Event();
        Event drag=new Event();
        click.Action(msg->System.out.println("clicked at " +  msg));
        click.trigger("40,50,60");
    }
    
}

package HW;
import java.util.ArrayList;
public class StockSpanner {

    ArrayList<Integer> prices;  
    public StockSpanner() {
prices=new ArrayList<>();
        
    }
    
    public int next(int price) {
        prices.add(price);
        int n=prices.size()-1;
        int span=1;
        for(int i=n-1;i>=0;i--){
            if(prices.get(i)<=price){
                span++;
            }else{
                break;
            }
        }
        return span;
        
    }
}
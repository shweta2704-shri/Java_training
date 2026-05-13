package HW;

public class stringdemo {
    public static void main(String[] args) {
        boolean city=true;
        boolean age=true;
        boolean name=false;
        StringBuilder query =new StringBuilder("Select * from user where 1=1");
        if(city){
            query.append("AND city='Nagpur'");
        }
        if(age){
            query.append("AND age>25");
        }
        if(name){
            query.append("Order by name");
        }
        System.out.println(query.toString());
    }
}

package HW;
import java.util.Stack;
public class Validparaenthesis {
        public boolean isValid(String s) {
        Stack <Character> stack1 =new Stack();
        for(char c:s.toCharArray()){
            if(c=='('|| c=='{'|| c=='['){
                stack1.push(c);
            }else if(stack1.isEmpty()){
                    return false;   
                    char top=stack1.pop();
                    if((c==')' && top!='(') || (c=='}' && top!='{') || (c==']' && top!='[')){
                        return false;
                }
            

        }
        }
        return stack1.isEmpty();
    
    
    public static void main(String[] args){
String s="({[()]})";
System.out.println(isValid(s));
    }
    
}
}
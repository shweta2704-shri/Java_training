package HW;

public class RemoveVowels {
    public static void main(String[] args) {
        String s= "Beautiful Day is TOday";
        StringBuilder s1=new StringBuilder(s) ;     
        for(int i=0;i<s1.length();i++){
            char ch=s1.charAt(i);
            if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u' ||
               ch=='A' || ch=='E' || ch=='I' || ch=='O' || ch=='U'){

                s1.deleteCharAt(i);
                i--;
            }


        }
        System.out.println(s1);
    }
}

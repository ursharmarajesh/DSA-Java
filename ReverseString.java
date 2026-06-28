//reverse a string using stack
import java.util.Scanner;
import java.util.Stack;

public class ReverseString {
    public static void main(String[] args) {
        Stack st = new Stack();
        Scanner sc=new Scanner(System.in);
        
        System.out.println("enter the string");
        String s=sc.nextLine();
        sc.close();
        for(int i=0;i<s.length();i++)
        {
            st.push(s.charAt(i));
        }
        while (!st.empty()) {
            System.out.print(st.pop());
        }

    }
}


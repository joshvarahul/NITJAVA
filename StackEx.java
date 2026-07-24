import java.util.Stack;
public class StackEx{
    public static void main(String[] args){
        Stack<Integer> stack=new Stack<>();
        System.out.println(stack.isEmpty());
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        System.out.println(stack.pop());
        System.out.println(stack.peek());
       //reverse a string using stack
        // String str="Strings";
        // Stack<Character> stack1=new Stack<>();
        // for(int i=0;i<str.length();i++){
        //         stack1.push(str.charAt(i));
        //     }
        //     for(int i=0;i<str.length();i++){
        //     System.out.println(stack1.peek());
        //     stack1.pop();
        // }
        String s="Sahith";
        Stack<Character> st=new Stack<>();
        StringBuilder sb=new StringBuilder();
        for(char c:s.toCharArray()){
            st.push(c);
        }
        while(!st.isEmpty()){
            
        }
        }
        
 }

import java.util.Stack;

public class stackimplementation {
    public static void main(String[] args) {
        Stack<Integer> s=new Stack<>();
        s.push(34);
        s.push(22);
        s.push(92);
    System.out.println(s.pop());
       System.out.println(s.peek());
       System.out.println(s.size());

    }
}

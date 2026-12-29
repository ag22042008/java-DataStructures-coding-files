import java.util.*;

public class nextgreaterelementatright {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        long[] a = new long[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextLong();
        }

        Stack<Long> stack = new Stack<>();
        long[] result = new long[n];
        result[n - 1] = -1;
        stack.push(a[n - 1]);
        for (int i = n - 2; i >= 0; i--) {
           while (!stack.isEmpty()&&a[i]>=stack.peek()) {
             stack.pop();
           }
           if(stack.isEmpty()){
              result[i]=-1;
              stack.push(a[i]);
           }
           else{
             result[i]=stack.peek();
             stack.push(a[i]);
           }
        }
       for (int i = 0; i < result.length; i++) {
          System.out.print(result[i]+" ");
       }
    }
    
}

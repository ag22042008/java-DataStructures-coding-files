import java.util.*;
// elements looking for their next greater eleement  approach2 mostly used
public class nextgreaterelementatright2 {
    //always this as we are controlling index
    //distance btw next greater and element
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        long[] a = new long[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextLong();
        }
        /////value
        Stack<Integer> stack = new Stack<>();
        long[] result = new long[n];
        
        // we will now keep the elements which are looking for the next greater element
        for (int i = 0; i < a.length; i++) {
            while(!stack.isEmpty()&&a[i]>a[stack.peek()]){
                result[stack.peek()]=a[i];
               
                stack.pop();
            }
            
                stack.push(i);
            
        }
        while (!stack.isEmpty()) {
            result[stack.peek()]=-1;
            stack.pop();
        }
       for (int i = 0; i < result.length; i++) {
          System.out.print(result[i]+" ");
       }
    }
    
}


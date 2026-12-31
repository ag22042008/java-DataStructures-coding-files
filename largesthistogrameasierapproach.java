import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

class largesthistogramareaeasierapproch {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        long n = Long.parseLong(br.readLine().trim());
        long[] arr = new long[(int) n];
        StringTokenizer st = new StringTokenizer("");
        for (int i = 0; i < n; i++) {
            while (!st.hasMoreTokens())
                st = new StringTokenizer(br.readLine());
            arr[i] = Long.parseLong(st.nextToken());

        }
    }
}

    // Approach
    // ap sbse bda area ek plank ka find kr skte ho kaise?
    // ap rectangle ko kha tk width me paint kr skte ho us height ke jb tk usse
    // chota koi element nhi mil jata agar piche nhi milta to wo -1 yani akhri tk
    // wrna age short nhi milta to n tk jayega
    // to problem becomes the distance of the element from the left and right
    // shortest we then calculate their duri +-1 for the element bar not counted
    // twice
    // height for each bar area will be its value and u can calculate each bar max
    // area and max of all will be ans
class Sk{
    public  long maximumArea(long arr[], long n) {
        int size=arr.length;
        // all bars max area ka max
        long ans=0;
        int []smallerleft=smallerleftelement(arr,arr.length); // left shortest element of that bar 
        int[]smallerright=smallerrightelement(arr, size);
        for (int i = 0; i < arr.length; i++) {
            long width=smallerright[i]-smallerleft[i]-1;//that bar length not count twice
            long height=arr[i];
            ans=Math.max(ans, height*width);
        }
        return ans;
}
     public static int[] smallerleftelement(long[] arr, int length) {
       int n=arr.length;
       Stack<Integer> s=new Stack<>();
       int[]ans=new int[n];
       for (int i = n-1; i >=0; i--) {
           while(!s.isEmpty()&&arr[i]<arr[s.peek()]){
                ans[s.peek()]=i;
                s.pop();
           }
           s.push(i);
       }
       while(!s.isEmpty()){
          ans[s.peek()]=-1; // last tk jayega piche agar chota element na mile 
          s.pop();
       }
       return ans;
    }
    public static int[] smallerrightelement(long[] arr, int length) {
         int n=arr.length;
       Stack<Integer> s=new Stack<>();
       int[]ans=new int[n];
       for (int i = 0; i <n; i++) {
           while(!s.isEmpty()&&arr[i]<arr[s.peek()]){
                ans[s.peek()]=i;
                s.pop();
           }
           s.push(i);
       }
       while(!s.isEmpty()){
          ans[s.peek()]=n; //koi chota element nhi mile to age n tk ja skta hai 
          s.pop();
       }
       return ans;
    }
}

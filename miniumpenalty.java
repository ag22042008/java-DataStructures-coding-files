import java.util.*;
import java.io.*;
// chat history-> https://claude.ai/chat/be4d77a9-0748-439c-b29a-9ae33071bd63
class Solution300
{
    public static int solve(int n,int m,int arr[])
    {
        int s=1;
        int e=Arrays.stream(arr).sum();
        int ans=0;
        while(s<=e){
            int middle=s+(e-s)/2;
            if(ispossible(arr,n,middle,m)){
                ans=middle;
                e=middle-1;
            }
            else{
                s=middle+1;
            }
        }
        return ans;
    }

    public static boolean ispossible(int[] arr, int n, int minpenalty, int m) {
      
    long total = 0;
    for (int i = 0; i < n; i++) {
        total += (arr[i]-1)/minpenalty;   // cuts for arr[i] using the formula above
    }
    return total <= m;         // <  or  <=  ?

    }
}
public class miniumpenalty {
    public static void main(String args[]) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt(), m = input.nextInt();
        int[] arr;
        arr= new int[n];
        for(int i = 0; i < n; i++)arr[i]=input.nextInt();
        System.out.println(Solution300.solve(n,m,arr));
    }
}

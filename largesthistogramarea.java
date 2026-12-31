import java.util.*;
import java.lang.*;
import java.io.*;

class Main {
    
    
	public static void main (String[] args) throws IOException {
	BufferedReader br = new BufferedReader(new InputStreamReader(System.in));	
        long n = Long.parseLong(br.readLine().trim());
        String inputLine[] = br.readLine().trim().split(" ");
        long[] arr = new long[(int)n];
        for(int i=0; i<n; i++)arr[i]=Long.parseLong(inputLine[i]);
        System.out.println(new Solution().maximumArea(arr, n));
	}
}
// Approach

// Har plank ko ek baar height maano. Uska rectangle dono taraf tab tak failta hai jab tak chhota plank na mile.
// Stack mein un planks ke index rakho jinko abhi daayin taraf chhota plank nahi mila.
// Jab aane wala plank top se chhota ho, to top ko pop karo. Aane wala plank uski daayin wall hai, aur naya top baayin wall.
// Popped plank se height lo aur walls se width:
// stack khali nahi: i - peek - 1
// stack khali: i
// area = height × width nikaal kar maximum rakho, phir current index push karo.
// Loop ke baad bache planks ko pop karo. Unki daayin wall n hai.

// Complexity

// Time: O(n), kyunki har index ek baar push aur ek baar pop hota hai.
// Space: O(n), stack ke liye.
class Solution {
    public static long maximumArea(long arr[], long n) {
        
        
        Stack<Integer> st=new Stack<>();
        long ans=0;
        st.push(0);
        for(int i=1;i<n;i++){
            while(!st.isEmpty()&&arr[st.peek()]>arr[i]){
                int x=st.pop();
                long height=arr[x];
                long width=0;
                if(st.isEmpty())width=i;
                else width=(i-x)+(x-st.peek()-1);// wo diwar ko nhi ginna aisa bhi kr skte ho i-x + st.peek-x-1 as -1 ek baar x ki width left me jod chuke
                long area=height*width;
                ans=Math.max(ans,area);
                
                
                
            }
            
                st.push(i);
            
        }
        while(!st.isEmpty()){
            long x=arr[st.pop()];
            long width= st.isEmpty() ? n : n - st.peek() - 1;
            ans=Math.max(ans,width*x);
            }
        
        return ans;

    }
}

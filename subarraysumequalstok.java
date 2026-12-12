
/*
 MY MISTAKES:

 1. Stored an index instead of a count.
    The map held prefixsum -> first index. The question asks HOW MANY
    subarrays, so the map must hold prefixsum -> how many times it has appeared.

 2. Wrong starting entry.
    Used s.put(0, -1). With counts, the empty prefix has been seen once,
    so it must be s.put(0, 1).

 3. Added 1 to ans instead of the stored count.
    If prefixsum - K has appeared c times, c subarrays end at this index,
    so ans += count, not ans++.

 4. Wrong order of operations.
    I updated the map first and then looked up, so a prefix could match
    itself (e.g. arr = [0], K = 0 gave 2 instead of 1).
    Correct order: add element -> look up prefixsum - K -> then update the map.

 5. Wrapped the update in "if (!containsKey)".
    That stopped the count from increasing when a prefix sum repeated.
    getOrDefault(prefixsum, 0) + 1 already handles both new and existing keys,
    so no if is needed.
*/
import java.io.*;
import java.util.*;
 
 class Solution1309
{
         static int solve(int N, int[] arr, int k){
          HashMap<Integer,Integer>s=new HashMap<>();
          int prefixsum=0;
          int ans=0;
          s.put(0,1);
        for (int i = 0; i < arr.length; i++) {
            prefixsum+=arr[i];
             if(s.containsKey(prefixsum-k)){
                
                ans+=s.get(prefixsum-k);
                
            }
            
                s.put(prefixsum,s.getOrDefault(prefixsum,0)+1);
            
           
        }
       
        return ans;
    
    }
}
public class subarraysumequalstok {

       
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter wr = new PrintWriter(System.out);
         int N = Integer.parseInt(br.readLine().trim());
         String[] arr_Arr = br.readLine().split(" ");
         int[] Arr = new int[N];
         for(int i_Arr = 0; i_Arr < arr_Arr.length; i_Arr++)
         {
         	Arr[i_Arr] = Integer.parseInt(arr_Arr[i_Arr]);
         }
         int K = Integer.parseInt(br.readLine().trim());
 
         int out_ =  Solution1309.solve(N, Arr, K);
         System.out.println(out_);
 
         wr.close();
         br.close();
    }
        
}

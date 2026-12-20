import java.util.*;

class newkeyform{
    public int longestSubarray(int[] arr){
      HashMap<String,Integer>store=new HashMap<>();
      store.put("0#0",-1);
      int z=0;
      int o=0;
      int t=0;
      int ans=-1;
      for (int i = 0; i < arr.length; i++) {
          if(arr[i]==0)z++;
          if(arr[i]==1)o++;
          if(arr[i]==2)t++;
          String key=(o-z) + "#" + (t-o);
          if(!store.containsKey(key))store.put(key,i);
          else{
            ans=Math.max(ans,i-store.get(key));
          }
          
      }
      return ans;
    }
}

public class longestsubarraywithequalfreq {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        int n = scn.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = scn.nextInt();
        }
        newkeyform Obj =  new newkeyform();
        System.out.println(Obj.longestSubarray(arr));
        scn.close();
    }
}

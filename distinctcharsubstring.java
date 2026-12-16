import java.util.HashMap;
import java.util.Scanner;
// 1. end wale character c ko window mein jodo.
// 2. c repeat hua to window invalid hai.
// 3. Left se tab tak nikalo jab tak c ka count 1 na ho jaye.
// 4. Saaf window mein end pe khatam hone wale substrings = end - start + 1.
// 5. end aage badhao.
// Time: O(n), kyunki start aur end sirf aage jate hain.
public class distinctcharsubstring {
     public static long DistinctCharacterSubstring(String s){
       
       int start=0;
       int end=0;
       long ans=0;
       HashMap<Character,Integer>store=new HashMap<>();
       while(end<s.length()){
          char c=s.charAt(end);
          store.put(c, store.getOrDefault(c, 0)+1);
          while(store.get(c)>1){ // window is valid only when every char occurs once 
               char ch=s.charAt(start);
               store.put(ch, store.getOrDefault(ch, 0)-1);
               if(store.get(ch)==0)store.remove(ch);
               start++;
          }
          ans+=end-start+1;//each character give 3 unique strings and after shrinking we have kept because of duplicates removal
          end++; // expanding if it is valid window
          
       }
      return ans;
      
        
    }

    public static void main(String[] args) throws Throwable {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        long ans = DistinctCharacterSubstring(s);
        System.out.println(ans);
    }
}

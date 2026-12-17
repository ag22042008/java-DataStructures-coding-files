import java.util.*;

class hashsolve {
    public String SmallestSubstring(String a, String b) {
        int []freqarr=new int[26];
        for (int i = 0; i < b.length(); i++) {
            char c=b.charAt(i);
            freqarr[c-'a']++;
        }
        int start=0;
        int end=0;
        int stIdx=-1;
        int ans=Integer.MAX_VALUE;
        int count=b.length();  // the need of the total char required 
        while(end<a.length()){
            char ch=a.charAt(end);
            if(freqarr[ch-'a']>0){
                count--;
            }
            freqarr[ch-'a']--;
            //the shrinking phase window valid only till count is 0
            while(count==0){
                if(end-start+1<ans){
                   ans=end-start+1;
                   stIdx=start;
                }
                char c=a.charAt(start);
                // jb shrink tb us char ko choro ge to usme increase kroge freq aga
                freqarr[c-'a']++;
                if(freqarr[c-'a']>0)count++;
                start++;
            }
            end++;
        }
        if(stIdx==-1)return "";
        
        return a.substring(stIdx, stIdx+ans);

    }
}

public class SmallestSubstring {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String a = sc.next(), b = sc.next();
	    hashsolve Obj = new hashsolve();
        System.out.println(Obj.SmallestSubstring(a, b));
    }
}

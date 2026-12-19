import java.io.*;
import java.util.*;

class min{
    public String minWindow(String s, String t) {
        if(s.length()<t.length())return "";
        HashMap<Character,Integer>store=new HashMap<>();
        for (int i = 0; i < t.length(); i++) {
            char ch=t.charAt(i);
            store.put(ch, store.getOrDefault(ch, 0)+1);
        }
        int stIdx=-1;
        int start=0;
        int end=0;
        int ans=Integer.MAX_VALUE;
        int count=t.length();
        while(end<s.length()){
            char c=s.charAt(end);
            
            store.put(c, store.getOrDefault(c,0)-1);
            if(store.get(c)==0)count--;
            while(count==0){
                if(end-start+1<ans){
                    ans=end-start+1;
                    stIdx=start;
                }
                char ch=s.charAt(start);
                store.put(ch,store.getOrDefault(ch, 0)+1);
                if(store.get(ch)>0)count++; // need tb bdaoge jb koi char wps positive ho ya use chodo jo needed ho
                start++;
            }
            end++;
        }
        if(stIdx==-1)return "";
        return s.substring(stIdx,stIdx+ans);


    }
}

public class minWindowSubstring {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s,t;
        s = sc.next();
		t = sc.next();
        min Obj = new min();
        System.out.print(Obj.minWindow(s,t));
    }
}

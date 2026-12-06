import java.util.*;

class Solution22000 {
   boolean areAnagram(String c1, String c2) {
       if(c1.length()!=c2.length())return false;
       Map<Character,Integer>freq1=new HashMap<>();
       Map<Character,Integer>freq2=new HashMap<>();
       for (int i = 0; i < c1.length(); i++) {
          freq1.put(c1.charAt(i),freq1.getOrDefault(c1.charAt(i), 0)+1);
       }
        for (int i = 0; i < c2.length(); i++) {
          freq2.put(c2.charAt(i),freq2.getOrDefault(c2.charAt(i), 0)+1);
       }
       for ( char c: freq1.keySet()) {
           if(!freq2.containsKey(c)) return false;
           else if(freq1.get(c)!=freq2.get(c))return false;       
       }
       return true;
    }
}

public class validanagram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str1 = sc.nextLine();
        String str2 = sc.nextLine();
        Solution22000 Obj = new Solution22000();
        
        if (Obj.areAnagram(str1, str2))
            System.out.println("Yes");
        else
            System.out.println("No");
    }
}

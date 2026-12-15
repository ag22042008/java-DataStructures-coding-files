import java.util.*;

public class distinctwindow {

    public static String DistinctWindow(String s){
        int distinct=0;
        int n=s.length();
         // for char count or whereever u need a character processing always create a character array
         // firstly count the distinct no of charaters
         boolean[]charstore=new boolean[26];
         for (int i = 0; i < n; i++) {
            char c=s.charAt(i);
            //c-a to calculate the index of the character
            if(charstore[c-'a']==false){
                charstore[c-'a']=true;
                distinct++;
            }
        }
        int start=0;
        int end=0;
        int ans=n;//as worst ans can be the max string length
        int startIdx=0;// to maintain the start for the final shortest string 
// creating a freqmap->unique character with its frequency
        HashMap<Character,Integer> store=new HashMap<>();
// as both start and end does not visit the character it has processed the complexity of the loop-O(n+n)->O(n)
        while(end<s.length()){
           // putting the character 
           char c=s.charAt(end);
           store.put(c,store.getOrDefault(c, 0)+1);
           // now checking if the window is valid as store contains the distinct characters we  have seen till now
           while(store.size()==distinct){
              //updating the anslength only when the length is small then prevlength updated 
              if(end-start+1<ans){
                 ans=Math.min(ans, end-start+1);
                 startIdx=start;
              }
              // shrinking the window 
              char ch=s.charAt(start);
              store.put(ch, store.getOrDefault(ch, 0)-1); //decreasing the frequency of the character as soon as we cross it 
              if(store.get(ch)==0){
                 store.remove(ch);
              }
              start++; //shrinking the window 
           }
           // expanding the window as soon as it is invalid
           end++;
        }
        return s.substring(startIdx,startIdx+ans);

    }

    public static void main(String[] args) throws Throwable {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        String ans = DistinctWindow(s);
        System.out.println(ans);
        sc.close();
    }
}
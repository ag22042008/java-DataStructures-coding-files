import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;

public class groupanagrams {
    static String sortingfuncstring(String k){
         char[]s =k.toCharArray();
         Arrays.sort(s);
         return String.valueOf(s);
         
     }
     static void printAnagramsTogether(String wordArr[], int size) {
        ///////sorted value of anagram,list of strings matching to that anagram
        HashMap<String,ArrayList<String>> store=new HashMap<>();
        List<String>ans=new ArrayList<>();
        for (int i = 0; i < wordArr.length; i++) {
            if(!store.containsKey(sortingfuncstring(wordArr[i]))){
               store.put(sortingfuncstring(wordArr[i]), new ArrayList<>());
               ArrayList<String> anagram=new ArrayList<>();
               anagram.add(wordArr[i]);
               store.put(sortingfuncstring(wordArr[i]),anagram);
               ans.add(wordArr[i]);
            }
            else{
             ArrayList<String> k=store.get(sortingfuncstring(wordArr[i]));
             k.add(wordArr[i]);
             store.put(sortingfuncstring(wordArr[i]),k);
            }
        }
        Collections.sort(ans);
        List<String>finalans=new ArrayList<>();
        for (String k:ans ) {
            String key=sortingfuncstring(k);
            finalans.addAll(store.get(key));
        }

        for (String string : finalans) {
            System.out.print(string+" ");
        }
    }

    // Driver program to test above functions
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String[] wordArr = new String[n];
        for (int i = 0; i < n; i++)
            wordArr[i] = sc.next();
        sc.close();
        printAnagramsTogether(wordArr, n);
    }
}

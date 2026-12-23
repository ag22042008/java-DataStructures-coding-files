import java.util.*;

class forest{
    public int numRabbits(int[] answers) {
               //ANS AND HOW MAY TIME RABBITS ANS THAT
        HashMap<Integer,Integer>store =new HashMap<>();
        for (int i = 0; i < answers.length; i++) {
            store.put(answers[i],store.getOrDefault(answers[i], 0)+1);
        }
        int totalrabbits=0;
        for (int answer: store.keySet()) {
            int freq=store.get(answer);
            int groups=Math.ceilDiv(freq, answer+1) ;// kitno ne same ans bola aur kitniseats hai per group (eg total people / per row capacity)
            
            totalrabbits+=(groups*(answer+1)); // groups jitne bne hr ek group me kitne aaskte hai
        }
        return totalrabbits;
    }
}

public class rabbitsinforest{
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        int n = scn.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = scn.nextInt();
        }
        forest Obj =  new forest();
        System.out.println(Obj.numRabbits(arr));
    }
}

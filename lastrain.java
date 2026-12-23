import java.util.*;

/*
 * APPROACH: Avoid Flood in the City (HashMap + TreeSet, greedy)
 *
 * Problem ki dikkat: dry day par pata nahi hota ki kaunsi lake sukhani hai,
 * kyunki future ki baarish abhi dikhi nahi.
 *
 * Trick: dry day par abhi decide MAT karo. Bas uska index yaad rakho.
 * Jab kisi lake par DOBARA baarish aaye, tab piche dekh kar decide karo:
 * "pichli baarish ke baad wali koi free dry day thi?"
 *
 * Do cheezein yaad rakhte hain:
 *   store    : HashMap  lake -> uski last baarish ka din (index)
 *   storedry : TreeSet  abhi tak ke free (unused) dry days ke index, sorted
 *
 * Dobara baarish par (lake L, aaj ka din i):
 *   1. last = store.get(L)
 *   2. d = storedry.higher(last)  -> last ke baad wali SABSE CHHOTI free dry day
 *   3. d mili  -> us din L ko sukhao (rain[d] = L), d ko set se hata do
 *      d na mili -> flood pakka, empty array return
 *   4. store.put(L, i) -> last rain ka din update
 *
 * Sabse chhoti valid dry day kyun? Baad wali dry days aage ki baarish
 * ke kaam aa sakti hain, isliye jitni pehli valid mile wahi kharch karo.
 *
 * Time: O(n log n)   Space: O(n)
 */
public class lastrain
{
    static int[] avoidFlood(int[] rains)
    {
        // Free dry days ke index, sorted rakhe taaki higher() O(log n) mein mile
        TreeSet<Integer>storedry=new TreeSet<>();

        // Answer array: baarish wale din -1, dry day par sukhayi hui lake ka number
        int[]rain=new int[rains.length];

        // lake number -> us lake ki last baarish ka din (index)
        Map<Integer,Integer>store=new HashMap<>();

        for (int i = 0; i < rains.length; i++) {

            // Case 1: dry day. Abhi kuch sukhana decide nahi karte,
            // bas index save karte hain, baad mein kisi lake ke kaam aayega.
            if(rains[i]==0){
                storedry.add(i);
                
            }

            // Case 2: lake par pehli baar baarish. Flood ka darr nahi, bas record karo.
            if(!store.containsKey(rains[i])&&rains[i]!=0){
              store.put(rains[i], i);
              rain[i]=-1; // baarish wale din hamesha -1
            }

            // Case 3: lake par dobara baarish. Pehle se full hai, toh sukhane wali dry day chahiye.
            else if(store.containsKey(rains[i])&&rains[i]!=0) {

                // higher(x) = x se STRICTLY bada sabse chhota element, nahi mile toh null.
                // Yahan x = last baarish ka din, yaani us din ke baad wali pehli free dry day.
                if(storedry.higher(store.get(rains[i]))!=null){

                    // Us dry day par isi lake ko sukhao
                    rain[storedry.higher(store.get(rains[i]))]=rains[i];
                    // Woh dry day use ho gayi, set se hata do taaki dobara use na ho
                    storedry.remove(storedry.higher(store.get(rains[i])));

                    // Update sabse aakhir mein: pehle purani value se dry day dhoondhi,
                    // ab lake ki last baarish ka din aaj (i) ho gaya
                    store.put(rains[i], i); // ise agar pehle kr doge wo naya day se just higher dhundega isliye use last me hi rkho update kp

                    rain[i]=-1; // aaj baarish ka din hai, isliye -1
                }
                else{
                    // Last baarish ke baad koi free dry day nahi mili: flood bachana impossible
                    return new int[0];
                }
            }
        }
         if(storedry.size()>0){
           for(int x:storedry){
              rain[x]=1; // koi bhi lake for left dry days
           } 
        }
        return rain;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt(); // rains array ki length
        int[] rains = new int[n];
        for(int i=0; i<n; i++)
        {
            rains[i] = input.nextInt();
        }
        int[] ans = avoidFlood(rains);
        for(int i=0; i<ans.length; i++)
        {
            System.out.print(ans[i]);
            System.out.print(" ");
        }
        // Empty array (flood) par kuch print nahi hota, isliye ek space print kiya
        if(ans.length==0)
        System.out.print(" ");
    }
}
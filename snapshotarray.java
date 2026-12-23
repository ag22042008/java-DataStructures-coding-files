import java.util.*;

/*
 * APPROACH: Snapshot Array (TreeMap per index, store only changes)
 *
 * Problem: snap() must "photograph" the whole array, but copying the full
 * array on every snap would cost (length * snaps) memory, up to 2.5 * 10^9 numbers.
 *
 * Key idea: a snapshot only needs to remember what CHANGED.
 * Every index keeps its own history:
 *
 *   store[index] = TreeMap { snap_id when it changed : value it changed to }
 *
 * Rules:
 *   - set(index, val): record the change under the CURRENT snap_id
 *     (the id of the next photo). Setting twice before a snap overwrites,
 *     which is right because only the latest value matters.
 *   - snap(): copies nothing. It returns the current id and moves the counter on.
 *   - get(index, snap_id): the value is the LAST change made at or before that
 *     snap_id, so we need the largest key <= snap_id (floorEntry).
 *     We can't use plain get(snap_id), because that exact key often doesn't
 *     exist (the index may not have changed at that snap).
 *   - put(0, 0) at the start: every index begins as 0, and this guarantees
 *     floorEntry never returns null (snap_id is always >= 0).
 *
 * Example: set 3 34 -> snap(0) -> set 3 5 -> snap(1)
 *   store[3] = {0:34, 1:5}
 *   get 3 0 -> floorEntry(0) = key 0 -> 34
 *   get 3 1 -> floorEntry(1) = key 1 -> 5
 *
 * Time: set O(log s), snap O(1), get O(log s)   (s = changes at that index)
 * Space: O(length + number of set calls)
 */
public class snapshotarray
{ 
    // store[i] holds the history of index i: snap_id -> value
    static TreeMap<Integer,Integer>[]store;

    // id that the NEXT snap() will return (also the id the current sets belong to)
    static int snap_id=0;

    // Plays the role of the constructor: build one TreeMap per index
    public static void SnapshotArray(int length) {
        
        store=new TreeMap[length];
        for(int i=0;i<length;i++){
            store[i] = new TreeMap<Integer, Integer>();
            store[i].put(0,0); // initial value of every element is 0, from snap 0 onwards
        }
    }

    // Record the new value for this index under the current snap_id.
    // If the same snap_id key already exists, put() overwrites it.
    public static void set(int index, int val) {
       store[index].put(snap_id,val);
    }

    // Take a snapshot: nothing is copied. Return the current id, then increment.
    public static int snap() {
      return snap_id++;
    }

    // Find the latest change at or before the requested snap.
    // floorEntry(k) = entry with the largest key <= k.
    // NOTE: the parameter snap_id shadows the static field here, so this uses
    // the snap asked for, not the current counter.
    public static int get(int index, int snap_id) {
        return store[index].floorEntry(snap_id).getValue();
    }

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		int n = input.nextInt(); // number of operations
		String temp;
		int param1, param2;
		param1 = input.nextInt(); // length of the snapshot array
        SnapshotArray(param1); // initialise the structure
        String[] arr = new String[n]; // unused
		for (int i = 0; i < n; i++){

            temp = input.next(); // operation name: set / get / snap
            // set and get take two numbers, snap takes none
		    if(temp.equals("set") || temp.equals("get"))
            {
              param1 = input.nextInt();
              param2 = input.nextInt();
              if(temp.equals("set"))
              {
                  set(param1, param2); // set index value, prints nothing
              }
              else{
                  System.out.println(get(param1, param2)); // get index snap_id, prints the value
              }
            }
            else{
                System.out.println(snap()); // snap prints its id
            }
		}
        
	}
}

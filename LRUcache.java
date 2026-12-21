import java.util.*;

public class LRUcache {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int cap = sc.nextInt(), q = sc.nextInt();
        String[] queries = new String[q];
        for (int i = 0; i < q; i++) {
            String s = sc.next();
            if (s.equals("GET"))
                s += " " + sc.nextInt();
            else
                s += " " + sc.nextInt() + " " + sc.nextInt();
            queries[i] = s;
        }
        sc.close();
        LRU lruCache = new LRU(cap);
        for (String s : queries) {
            String[] arr = s.split(" ");
            if (arr.length == 3)
                lruCache.set(Integer.parseInt(arr[1]), Integer.parseInt(arr[2]));
            else
                System.out.println(lruCache.get(Integer.parseInt(arr[1])));
        }
    }
}
class Node{
    int value;
    int key;
    Node next;
    Node prev;
    public Node(int key,int value){
        this.key=key;
        this.value=value;
    }
}
class LRU {
          //FREQ //FULL KEY+VALUE TO DOUBLY LINKED LIST NODE as it will provide a reference for the doubly linked list for o(1) deletion
    HashMap<Integer,Node> store;
    int capacity;// the capacity of the cache
    Node head;// THE FIRST NODE OF THE LINKED LIST
    Node tail;// the LAST NODE OF THE LINKEDLIST
    // CONSTRUCTOR ALL  VARIABLE SHOULD BE INITIALISED HERE 
    public LRU(int capacity) {
       store=new HashMap<>();
       this.capacity=capacity;
       head= new Node(-1,-1); // declaring new head node
       tail=new Node(-1,-1); //tail nodes
       head.next=tail;
       tail.prev=head;
      
       
    }

    public int get(int key) {
        // there is two case possibilty in this if key exist or if not exist
        if(!store.containsKey(key)){
            return -1;
        }
        
            Node x =store.get(key);
            deleteNode(x);// once fetched this node is deleted and maked to be inserted in front as this will the most recently used 
            insertNode(x);//insert at front
            return x.value;// value is then given
        
    }

    public void set(int key, int value) {
        if(store.containsKey(key)){
            Node x=store.get(key);
            deleteNode(x); 
            insertNode(x);
            x.value=value;
            store.put(key,x);
        }
        else{
            if(store.size()>=capacity){
                Node lru=tail.prev;
                deleteNode(lru);// we have to delete the last node to make space for the new node
                store.remove(lru.key);// remove it from map as well
            }
            Node newnode=new Node(key, value);// making the new node 
                insertNode(newnode); // insertthe new node at front as most recently used
                store.put(key,newnode); // puttting the entry into map
        }
    }
    // now before set and get we have to implement add first after head and deletenode functions
    public  void deleteNode(Node node){
        Node prev =node.prev;
        Node Next =node.next;
        prev.next=Next;// deleting the node by removing node links
        Next.prev=prev;
        
    }
    public void insertNode(Node node){ // making the node also to put in hashmap will give its reference also so for 0(1) deletion
        Node Next=head.next;
        node.next=Next;
        node.prev=head;
        head.next=node;
        Next.prev=node;
        
    }
}
import java.io.*;
import java.util.*;

public class subarrayDivisbleByK {

    public static int subarrayDivisbleByK(int arr[], int n, int k){
        int prefixsum=0;
        HashMap<Integer,Integer> store =new HashMap<>();
        store.put(0,1);
        int ans=0;
        for(int i=0;i<n;i++){
            prefixsum=prefixsum+arr[i];
            
            if(store.containsKey(prefixsum%k)){
                ans+=store.get(prefixsum%k);
                
            }
            int mod =prefixsum%k;
            if(mod<0){
                mod+=k;
            }
            store.put(mod,store.getOrDefault(prefixsum%k,0)+1);
        }
        
        return ans;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int k=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;++i){
            arr[i]=sc.nextInt();
        }
        int result = subarrayDivisbleByK(arr, n, k);
        System.out.print(result);        
        System.out.println('\n');
    }
}
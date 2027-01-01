import java.io.*;
import java.util.*; 

class celibrityproblem{
    public static void main(String args[]) throws IOException { 
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int M[][] = new int[N][N];
        for(int i=0; i<N; i++)
            for(int j=0; j<N; j++)
                M[i][j] = sc.nextInt();
        System.out.println(new c().findCelebrity(M,N));
        sc.close();
    } 
} 
class c
{ 
    int findCelebrity(int M[][], int n)
    {   
        Stack<Integer>s=new Stack<>();
        for (int i = 0; i < n; i++) {
            s.push(i);
        }
        
        while(s.size()==1){
            int first=s.pop();
            int second=s.pop();
            if(M[first][second]==0){
                s.push(first);
            }
            else{
                s.push(second);
            }
        }
        
         int potentialceleb=s.pop();
         
        for (int i = 0; i < n; i++) {
           if(M[i][potentialceleb]==0&&i!=potentialceleb)return -1;
        }
        return potentialceleb;
    }

}
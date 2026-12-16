import java.util.*;

class recursesol{
    public static void helper(String s,ArrayList<String>s1,String currip,int dots ,int idx){
        if(dots>3){
            if(idx==s.length()){
              s1.add(currip);
            }
            return;
        }
        for(int i=1;i<=3;i++){
            if (idx + i > s.length())break ; //as we are continuesly doing idx+i which can cause out of bound error
            String currNum=s.substring(idx,idx+i);
            // prefix 0 not allowed for a two digitno //currNum>255to no action
            if(currNum.startsWith("0")&&currNum.length()>1||(i==3 &&Integer.parseInt(currNum)>255))continue;
            // all dots placed by you
            if(dots==3){
                 // idx+i ke bd hi place kroge na num jb 
                helper(s,s1,currip+currNum+"",dots+1,idx+i);
            }
            else{
                helper(s,s1,currip+currNum+".",dots+1,idx+i);
            }

        }
    }
    public ArrayList<String> ValidIP(String s){
        ArrayList<String>s1=new ArrayList<>();
        helper(s,s1,"",0,0);
        return s1;
    }
}

public class validipaddress {
    public static void main(String[] args) throws Throwable {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        recursesol obj = new recursesol();
        ArrayList<String> ans = obj.ValidIP(s);
        for(String i:ans){
            System.out.println(i);
        }
        sc.close();
    }
}

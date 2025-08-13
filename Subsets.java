import java.util.*;
public class Subsets{
    static java.util.List<java.util.List<Integer>>sub(int[]a){
        List<List<Integer>>r=new ArrayList<>();r.add(new ArrayList<>());
        for(int x:a){
            int sz=r.size();
            for(int i=0;i<sz;i++){List<Integer>t=new ArrayList<>(r.get(i));t.add(x);r.add(t);}
        }
        return r;
    }
    public static void main(String[]args){
        int[]a={1,2,3};System.out.println(sub(a));
    }
}

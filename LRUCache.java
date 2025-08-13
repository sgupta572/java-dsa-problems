import java.util.*;
public class LRUCache{
    class N{int k,v;N p,n;N(int k,int v){this.k=k;this.v=v;}}
    int c;java.util.Map<Integer,N>m=new java.util.HashMap<>();N h=new N(0,0),t=new N(0,0);
    public LRUCache(int c){this.c=c;h.n=t;t.p=h;}
    void add(N x){x.n=h.n;x.p=h;h.n.p=x;h.n=x;}
    void rem(N x){x.p.n=x.n;x.n.p=x.p;}
    public int get(int k){N x=m.get(k);if(x==null)return -1;rem(x);add(x);return x.v;}
    public void put(int k,int v){N x=m.get(k);if(x!=null){x.v=v;rem(x);add(x);}else{if(m.size()==c){N y=t.p;rem(y);m.remove(y.k);}N z=new N(k,v);add(z);m.put(k,z);}}
    public static void main(String[]args){
        LRUCache c=new LRUCache(2);c.put(1,1);c.put(2,2);System.out.println(c.get(1));c.put(3,3);System.out.println(c.get(2));
    }
}

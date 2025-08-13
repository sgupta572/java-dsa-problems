public class TrieBasic{
    static class T{T[]n=new T[26];boolean e;}
    T r=new T();
    public void ins(String w){T c=r;for(char x:w.toCharArray()){int i=x-'a';if(c.n[i]==null)c.n[i]=new T();c=c.n[i];}c.e=true;}
    public boolean srch(String w){T c=r;for(char x:w.toCharArray()){int i=x-'a';if(c.n[i]==null)return false;c=c.n[i];}return c.e;}
    public static void main(String[]args){
        TrieBasic t=new TrieBasic();t.ins("apple");System.out.println(t.srch("apple"));
    }
}

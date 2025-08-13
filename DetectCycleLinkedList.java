public class DetectCycleLinkedList{
    static class N{int v;N n;N(int v){this.v=v;}}
    static boolean has(N h){
        N s=h,f=h;
        while(f!=null&&f.n!=null){s=s.n;f=f.n.n;if(s==f)return true;}
        return false;
    }
    public static void main(String[]args){
        N a=new N(1);a.n=new N(2);a.n.n=new N(3);a.n.n.n=a.n;
        System.out.println(has(a));
    }
}

public class ClimbStairs{
    static int f(int n){
        if(n<=2)return n;
        int a=1,b=2;
        for(int i=3;i<=n;i++){int c=a+b;a=b;b=c;}
        return b;
    }
    public static void main(String[]args){
        System.out.println(f(5));
    }
}

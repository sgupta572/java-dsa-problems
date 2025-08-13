public class StockBuySell{
    static int maxP(int[]p){
        int mn=p[0],ans=0;
        for(int x:p){mn=Math.min(mn,x);ans=Math.max(ans,x-mn);}
        return ans;
    }
    public static void main(String[]args){
        int[]p={7,1,5,3,6,4};
        System.out.println(maxP(p));
    }
}

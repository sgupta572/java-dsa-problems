public class BestTimeToBuySellII{
    static int maxP(int[]p){
        int ans=0;
        for(int i=1;i<p.length;i++)if(p[i]>p[i-1])ans+=p[i]-p[i-1];
        return ans;
    }
    public static void main(String[]args){
        int[]p={7,1,5,3,6,4};
        System.out.println(maxP(p));
    }
}

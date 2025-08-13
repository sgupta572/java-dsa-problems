public class Knapsack01{
    static int ks(int[]w,int[]v,int c){
        int n=w.length;int[][]d=new int[n+1][c+1];
        for(int i=1;i<=n;i++)for(int j=0;j<=c;j++){
            d[i][j]=d[i-1][j];
            if(w[i-1]<=j)d[i][j]=Math.max(d[i][j],v[i-1]+d[i-1][j-w[i-1]]);
        }
        return d[n][c];
    }
    public static void main(String[]args){
        int[]w={2,3,4},v={4,5,6};
        System.out.println(ks(w,v,5));
    }
}

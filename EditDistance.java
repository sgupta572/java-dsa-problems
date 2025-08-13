public class EditDistance{
    static int ed(String a,String b){
        int n=a.length(),m=b.length();int[][]d=new int[n+1][m+1];
        for(int i=0;i<=n;i++)d[i][0]=i;for(int j=0;j<=m;j++)d[0][j]=j;
        for(int i=1;i<=n;i++)for(int j=1;j<=m;j++)
            d[i][j]=a.charAt(i-1)==b.charAt(j-1)?d[i-1][j-1]:1+Math.min(d[i-1][j-1],Math.min(d[i-1][j],d[i][j-1]));
        return d[n][m];
    }
    public static void main(String[]args){
        System.out.println(ed("horse","ros"));
    }
}

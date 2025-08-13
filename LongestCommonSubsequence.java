public class LongestCommonSubsequence{
    static int lcs(String a,String b){
        int n=a.length(),m=b.length();int[][]d=new int[n+1][m+1];
        for(int i=1;i<=n;i++)for(int j=1;j<=m;j++)
            d[i][j]=a.charAt(i-1)==b.charAt(j-1)?1+d[i-1][j-1]:Math.max(d[i-1][j],d[i][j-1]);
        return d[n][m];
    }
    public static void main(String[]args){
        System.out.println(lcs("abcde","ace"));
    }
}

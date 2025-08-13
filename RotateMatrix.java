public class RotateMatrix{
    static void rot(int[][]m){
        int n=m.length;
        for(int i=0;i<n;i++)for(int j=i;j<n;j++){int t=m[i][j];m[i][j]=m[j][i];m[j][i]=t;}
        for(int i=0;i<n;i++)for(int l=0,r=n-1;l<r;l++,r--){int t=m[i][l];m[i][l]=m[i][r];m[i][r]=t;}
    }
    public static void main(String[]args){
        int[][]m={{1,2,3},{4,5,6},{7,8,9}};rot(m);
        for(int[]r:m){for(int x:r)System.out.print(x+" ");System.out.println();}
    }
}

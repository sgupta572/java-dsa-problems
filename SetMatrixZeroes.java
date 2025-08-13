public class SetMatrixZeroes{
    static void set(int[][]m){
        int n=m.length,p=m[0].length;boolean r=false,c=false;
        for(int i=0;i<n;i++)if(m[i][0]==0)c=true;
        for(int j=0;j<p;j++)if(m[0][j]==0)r=true;
        for(int i=1;i<n;i++)for(int j=1;j<p;j++)if(m[i][j]==0){m[i][0]=0;m[0][j]=0;}
        for(int i=1;i<n;i++)if(m[i][0]==0)for(int j=1;j<p;j++)m[i][j]=0;
        for(int j=1;j<p;j++)if(m[0][j]==0)for(int i=1;i<n;i++)m[i][j]=0;
        if(c)for(int i=0;i<n;i++)m[i][0]=0;
        if(r)for(int j=0;j<p;j++)m[0][j]=0;
    }
    public static void main(String[]args){
        int[][]m={{1,1,1},{1,0,1},{1,1,1}};set(m);
        for(int[]x:m){for(int y:x)System.out.print(y+" ");System.out.println();}
    }
}

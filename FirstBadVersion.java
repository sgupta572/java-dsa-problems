public class FirstBadVersion{
    static int bad=4;
    static boolean isBadVersion(int v){return v>=bad;}
    static int fbv(int n){
        int l=1,r=n,ans=n;
        while(l<=r){
            int m=l+(r-l)/2;
            if(isBadVersion(m)){ans=m;r=m-1;}else l=m+1;
        }
        return ans;
    }
    public static void main(String[]args){
        System.out.println(fbv(10));
    }
}

public class MedianOfTwoSortedArrays{
    static double med(int[]a,int[]b){
        if(a.length>b.length)return med(b,a);
        int n=a.length,m=b.length,l=0,r=n;
        while(l<=r){
            int i=(l+r)/2,j=(n+m+2)/2-i;
            int l1=i==0?Integer.MIN_VALUE:a[i-1],r1=i==n?Integer.MAX_VALUE:a[i];
            int l2=j==0?Integer.MIN_VALUE:b[j-1],r2=j==m?Integer.MAX_VALUE:b[j];
            if(l1<=r2&&l2<=r1)return ((n+m)%2==0)?(Math.max(l1,l2)+Math.min(r1,r2))/2.0:Math.max(l1,l2);
            else if(l1>r2)r=i-1;else l=i+1;
        }
        return 0;
    }
    public static void main(String[]args){
        int[]a={1,3},b={2};System.out.println(med(a,b));
    }
}

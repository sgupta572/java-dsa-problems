public class MergeSortedArrays{
    static int[]merge(int[]a,int[]b){
        int i=0,j=0,k=0;int[]c=new int[a.length+b.length];
        while(i<a.length&&j<b.length)c[k++]=a[i]<=b[j]?a[i++]:b[j++];
        while(i<a.length)c[k++]=a[i++];
        while(j<b.length)c[k++]=b[j++];
        return c;
    }
    public static void main(String[]args){
        int[]a={1,3,5},b={2,4,6};int[]c=merge(a,b);
        for(int x:c)System.out.print(x+" ");
    }
}

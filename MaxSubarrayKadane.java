public class MaxSubarrayKadane{
    static int kad(int[]a){
        int b=a[0],c=a[0];
        for(int i=1;i<a.length;i++){b=Math.max(a[i],b+a[i]);c=Math.max(c,b);}
        return c;
    }
    public static void main(String[]args){
        int[]a={-2,1,-3,4,-1,2,1,-5,4};
        System.out.println(kad(a));
    }
}

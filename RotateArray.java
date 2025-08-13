public class RotateArray{
    static void rot(int[]a,int k){
        k%=a.length;
        rev(a,0,a.length-1);
        rev(a,0,k-1);
        rev(a,k,a.length-1);
    }
    static void rev(int[]a,int i,int j){
        while(i<j){int t=a[i];a[i]=a[j];a[j]=t;i++;j--;}
    }
    public static void main(String[]args){
        int[]a={1,2,3,4,5,6,7};rot(a,3);
        for(int x:a)System.out.print(x+" ");
    }
}

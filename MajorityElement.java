public class MajorityElement{
    static int maj(int[]a){
        int c=0,x=0;
        for(int n:a){if(c==0){x=n;c=1;}else c+=n==x?1:-1;}
        return x;
    }
    public static void main(String[]args){
        int[]a={2,2,1,1,1,2,2};
        System.out.println(maj(a));
    }
}

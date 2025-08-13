public class HouseRobber{
    static int rob(int[]a){
        int i1=0,i2=0;
        for(int x:a){int t=Math.max(i2,x+i1);i1=i2;i2=t;}
        return i2;
    }
    public static void main(String[]args){
        int[]a={2,7,9,3,1};System.out.println(rob(a));
    }
}

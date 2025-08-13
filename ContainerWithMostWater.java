public class ContainerWithMostWater{
    static int maxA(int[]h){
        int i=0,j=h.length-1,ans=0;
        while(i<j){
            ans=Math.max(ans,Math.min(h[i],h[j])*(j-i));
            if(h[i]<h[j])i++;else j--;
        }
        return ans;
    }
    public static void main(String[]args){
        int[]h={1,8,6,2,5,4,8,3,7};
        System.out.println(maxA(h));
    }
}

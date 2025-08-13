public class TwoSum{
    public static int[]twoSum(int[]a,int t){
        java.util.HashMap<Integer,Integer>m=new java.util.HashMap<>();
        for(int i=0;i<a.length;i++){
            int x=t-a[i];
            if(m.containsKey(x))return new int[]{m.get(x),i};
            m.put(a[i],i);
        }
        return new int[]{-1,-1};
    }
    public static void main(String[]args){
        int[]a={2,7,11,15};
        int[]r=twoSum(a,9);
        System.out.println(r[0]+","+r[1]);
    }
}

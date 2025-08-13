public class KMPSubstring{
    static int idx(String s,String p){
        if(p.length()==0)return 0;
        int n=s.length(),m=p.length();int[]l=new int[m];for(int i=1,j=0;i<m;i++){while(j>0&&p.charAt(i)!=p.charAt(j))j=l[j-1];if(p.charAt(i)==p.charAt(j))j++;l[i]=j;}
        for(int i=0,j=0;i<n;i++){while(j>0&&s.charAt(i)!=p.charAt(j))j=l[j-1];if(s.charAt(i)==p.charAt(j))j++;if(j==m)return i-m+1;}
        return -1;
    }
    public static void main(String[]args){
        System.out.println(idx("abxabcabcaby","abcaby"));
    }
}

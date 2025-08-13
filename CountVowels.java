public class CountVowels{
    static int cnt(String s){
        int c=0;
        for(char x:s.toLowerCase().toCharArray())if("aeiou".indexOf(x)>=0)c++;
        return c;
    }
    public static void main(String[]args){
        System.out.println(cnt("Hello World"));
    }
}

import java.util.Arrays;

public class anagram {
    public static String isAnagram(String a, String b) {
        if (a.length() != b.length()) {
            return "not anagram";
        }else{
            a=a.toLowerCase();
            b=b.toLowerCase();
            char ch1[]=a.toCharArray();
            char ch2[]=b.toCharArray();
            Arrays.sort(ch1);
            Arrays.sort(ch2);
            for(int i=0;i<ch1.length;i++){
                if(ch1[i]!=ch2[i]){
                    return "not anagram";
                }
            }
        }
        return "anagram";
    }
    public static void main(String[] args) {
        System.out.println(isAnagram("silent","listen"));

    }
}

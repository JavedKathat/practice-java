package string;

public class CountVowels {
    public static void main(String[] args) {
        String word = "programming";
        int count = 0;

        for(int i=0; i<word.length(); i++) {
            int charactar = word.charAt(i);
            if(charactar == 'A' || charactar== 'a' || charactar =='E' || charactar=='e' 
                ||charactar == 'I' || charactar == 'i' || charactar == 'O' ||charactar == 'o'
                || charactar == 'U' || charactar == 'u'
            ) {
                count++;
            }
        }
        System.out.println(count);
    }
}

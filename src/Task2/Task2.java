package Task2;

public class Task2 {
    public static int getCount(String str) {
        int count = 0;
        for(char vowels : str.toCharArray()){
            if(vowels == 'a'|| vowels == 'u' || vowels == 'e' || vowels == 'i' || vowels == 'o'){
                count++;
            }
        }
        return count;
    }

}

package Task4;

public class Task4 {
    public int squareDigits(int n) {
        String nums = "";
        for (char c : String.valueOf(n).toCharArray()){
            int num = Character.getNumericValue(c);
            nums += (num * num);
        }
        return Integer.parseInt(nums);
    }
}

import java.util.Arrays;
public class squareNumbersIn {
    public static int[] squareNumbersIn(int[] arr) {
        int count = 0;
for(int num : arr) {
if (isPerfectSquare(num)){

            count++;
}
}
        int[] squareNumbers = new int[count];
int j = 0;
for (int num : arr) {
if (isPerfectSquare(num)) {
squareNumbers[j++] = num;
}
}
	return squareNumbers;
}
    public static boolean isPerfectSquare(int num) {
        int sqrt = (int) Math.sqrt(num);
	return sqrt * sqrt == num;
}

public static void main(String[] args) {
int[] arr = {5, 6, 7, 8, 9, 10};
int[] squareNumbers = squareNumbersIn(arr);
System.out.println(Arrays.toString(squareNumbers));
}
}

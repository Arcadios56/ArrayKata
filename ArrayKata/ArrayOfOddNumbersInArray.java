import java.util.Arrays;
public class ArrayOfOddNumbersInArray {
    public static int[] oddNumbersIn(int[] arr) {
        int count = 0;
for(int num : arr) {
if (num % 2 != 0){

            count++;
}
}
        int[] oddNumbers = new int[count];
int j = 0;
for (int num : arr) {
if (num % 2 != 0) {
oddNumbers[j++] = num;
}
}
	return oddNumbers;
}
    public static void main(String[] args) {
        int[] arr = {50, 40, 30, 5, 1};
int[] oddNumbers = oddNumbersIn(arr);
System.out.println(Arrays.toString(oddNumbers));
}
}

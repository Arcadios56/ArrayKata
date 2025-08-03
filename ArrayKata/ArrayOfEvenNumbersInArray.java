import java.util.Arrays;
public class ArrayOfEvenNumbersInArray {
    public static int[] evenNumbersIn(int[] arr) {
        int count = 0;
for(int num : arr) {
if (num % 2 == 0){

            count++;
}
}
        int[] evenNumbers = new int[count];
int j = 0;
for (int num : arr) {
if (num % 2 == 0) {
evenNumbers[j++] = num;
}
}
	return evenNumbers;
}
    public static void main(String[] args) {
        int[] arr = {50, 40, 30, 20, 10};
int[] evenNumbers = evenNumbersIn(arr);
System.out.println(Arrays.toString(evenNumbers));
}
}

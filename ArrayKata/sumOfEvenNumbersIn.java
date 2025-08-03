public class sumOfEvenNumbersIn {
    public static int sumOfEvenNumbersIn(int[] arr) {
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
	if(arr[i] % 2 == 0){
            sum += arr[i];
}
}
        return sum;
}

    public static void main(String[] args) {
        int[] arr = {5, 4, 3, 2, 1};
        System.out.println("Sum of even numbers is(are): " + sumOfEvenNumbersIn(arr));
}
}

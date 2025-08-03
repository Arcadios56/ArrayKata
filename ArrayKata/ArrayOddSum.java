public classsumOfOddNumbersIn {
    public static int sumOfOddNumbersIn(int[] arr) {
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
	if(arr[i] % 2 != 0){
            sum += arr[i];
}
}
        return sum;
}

    public static void main(String[] args) {
        int[] arr = {50, 40, 30, 20, 10};
   System.out.println("Sum of odd numbers is(are): " + sumOfOddNumbersIn(arr));
}
}

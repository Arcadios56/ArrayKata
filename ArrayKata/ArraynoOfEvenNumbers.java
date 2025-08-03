public class ArraynoOfEvenNumbers {
    public static int noOfEvenNumbersIn(int[] arr) {
        int count= 0;
        for (int i = 0; i < arr.length; i++) {
	if(arr[i] % 2 == 0){
            count++;
}
}
        return count++;
}

    public static void main(String[] args) {
        int[] arr = {50, 40, 30, 20, 10};
System.out.println("Number of even numbers is : " + noOfEvenNumbersIn(arr));
}
}

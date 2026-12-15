package DSA_ARRAY_PRAC;

public class Find_sum_of_all_elements_in_an_arra_ArraY {
    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 40, 50};

        int sum = 0;

        for (int i = 0; i < arr.length; i++) {

            sum = sum + arr[i];

        }

        System.out.println("Sum = " + sum);
    }
}

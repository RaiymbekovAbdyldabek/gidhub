import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        boolean flag = false;
        int amountOfNumbers = 0;
        int sum = 0;

        double[] numbers = {1.5, 2.5, 3.5, -4.5, -5.6, -3.4, -5.9, 4.5, 3.4, -6.7 ,3.7, -8.8, 5.6, 4.6, -9.9,};
        System.out.println(Arrays.toString(numbers));

        for (double num: numbers) {
            if (num < 0) {
                flag = true;
            } if (num > 0 && flag) {
                amountOfNumbers++;
                sum += (int) num;
            }
        }

        System.out.println(sum + "/" + amountOfNumbers);
    }
}
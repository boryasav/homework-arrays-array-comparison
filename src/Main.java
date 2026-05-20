import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        // task 1
        System.out.println("Task 1");

        int[] inputArray1 = {12000, 55500, 28000, 28000, 43200};
        float[] outputArray1 = new float[4];

        int sum = 0, maxInt = -1, minInt = inputArray1[0];

        for (int element : inputArray1) {
            sum += element;

            if (element > maxInt)
                maxInt = element;

            if (element < minInt)
                minInt = element;
        }

        outputArray1[0] = sum;
        outputArray1[1] = maxInt;
        outputArray1[2] = minInt;
        outputArray1[3] = (float) sum / inputArray1.length;

        System.out.println("input: " + Arrays.toString(inputArray1));
        System.out.println("output: " + Arrays.toString(outputArray1));


        // task 2
        System.out.println("\nTask 2");

        int[] inputArray2 = {113344, 66300, 80000, 95000, 32850};
        float[] outputArray2 = new float[inputArray2.length];

        int outputIndex = 0;
        for (int element : inputArray2) {
            outputArray2[outputIndex] = (float) (element * 0.13);
            outputIndex++;
        }
        System.out.println("input: " + Arrays.toString(inputArray2));
        System.out.println("output: " + Arrays.toString(outputArray2));


        // task 3
        System.out.println("\nTask 3");

        int[] inputArray3 = {5000, 4870, 5600, 7800, 3500};
        boolean[] outputArray3 = new boolean[inputArray3.length];

        outputIndex = 0;
        for (int element : inputArray3) {
            if (element > 5000)
                outputArray3[outputIndex] = true;
            else
                outputArray3[outputIndex] = false;

            outputIndex++;
        }

        System.out.println("input: " + Arrays.toString(inputArray3));
        System.out.println("output: " + Arrays.toString(outputArray3));


        // task 4
        System.out.println("\nTask 4");

        int[] inputArray4 = {15450, 5000, 1682, -799, 3500};
        boolean outputArray4 = true;   // Array???

        for (int element : inputArray4) {
            if (element < 0) {
                outputArray4 = false;
                break;
            }
        }

        System.out.println("input: " + Arrays.toString(inputArray4));
        System.out.println("output: " + outputArray4);


        // task 5
        System.out.println("\nTask 5");

        int[] inputArray5 = {5450, 0, 1682, -2080, 3500};
        int outputArray5 = 0;   // Array???

        for (int element : inputArray5) {
            if (element > 0)
                outputArray5++;
        }

        System.out.println("input: " + Arrays.toString(inputArray5));
        System.out.println("output: " + outputArray5);
    }
}
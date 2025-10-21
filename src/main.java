import java.util.Random;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {

        Random rand = new Random();
        Scanner in = new Scanner(System.in);

        //task 1
        int[] dataPoints = new int[100];

        //task 2
        for (int i = 0; i < dataPoints.length; i++) {
            dataPoints[i] = rand.nextInt(100) + 1;
        }

        //task 3
        for (int i = 0; i < dataPoints.length; i++) {
            System.out.print(dataPoints[i]);
            if (i < dataPoints.length - 1) {
                System.out.print("|");
            }
        }

        //task 4
        int sum = 0;
        for (int i = 0; i < dataPoints.length; i++) {
            sum += dataPoints[i];
        }
        System.out.println(""); // added to create space
        System.out.println("The sum of the random array values is: " + sum);

        double average = sum / dataPoints.length;
        System.out.println("The average of the random array values is: " + average);

        //task 5
        int favoriteNumber = SafeInput.getRangeInt(in, "What is your favorite number?", 1, 100);
        System.out.println("Your favorite number is: " + favoriteNumber);

        //task 6
        int count = 0;
        for (int i = 0; i < dataPoints.length; i++) {
            if (dataPoints[i] == favoriteNumber) {
                count++;
            }
        }
        System.out.println("The value " + favoriteNumber + " shows up in the random array: " + count + " times.");

        //task 7
        int position = 0;
        boolean found = false;

        for (int i = 0; i < dataPoints.length; i++) {
            if (dataPoints[i] == favoriteNumber) {
                found = true;
                position = i;
                break;
            }
        }

        if (found) {
            System.out.println("The value " + favoriteNumber + " is found at the array index " + position);
        } else {
            System.out.println("The value " + favoriteNumber + " is not found in the random array.");
        }

        //task 8
        int max = dataPoints[0];
        int min = dataPoints[0];
        for (int i = 0; i < dataPoints.length; i++) {
            if (dataPoints[i] < min) {
                min = dataPoints[i];
            }
            if (dataPoints[i] > max) {
                max = dataPoints[i];
            }
        }
        System.out.println("The minimum value found in the random array is " + min);
        System.out.println("The maximum value found in the random array is " + max);
        System.out.println("Average of dataPoints is: " + getAverage(dataPoints));
    }

    //task 9
    public static double getAverage(int values[]) {
        int sum = 0;
        for (int i = 0; i < values.length; i++) {
            sum += values[i];
        }
        return sum / values.length;
    }
}

import java.util.Arrays;
import java.util.Scanner;

public class ArrayTask {
    //sorting, swapping values, and finding values in an array using different methods
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //defining my integer array
        int[] numbers = {2,5,8,3,4,6,10,15,20,1,11};

        //declaring and initialising variables
        int value;
        int index = -1;
        int first;
        int second;
        int firstIndex = -1;
        int secondIndex = -1;
        boolean presence = false;
        int[] sortedArray = new int[numbers.length];
        int num;
        int midpoint = numbers.length/2;
        boolean found = true;
        int num1;
        int num2;
        int loop = 0;

        //task 1 - finding the index of a given value in the array
        System.out.print("\nEnter a value to be searched for: ");
        value = scanner.nextInt();
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == value)
                index = i;
        }

        if (index >= 0) {
            System.out.println(value + " was found at index " + index);
        } else {
            System.out.println("Value not found in array");
        }

        index = -1; //resetting the index for future use


        //task 2 - swapping two given values
        System.out.println("\nEnter two numbers in the list to be swapped:");

        //ensuring that the numbers are in the array
        do {
            System.out.print("Number 1: ");
            first = scanner.nextInt();
            for (int number : numbers) {
                if (number == first) {
                    presence = true;
                    break;
                }
            }
            if (!presence)
                System.out.println("Number not found. Please try again");
        } while (!presence);

        do {
            System.out.print("Number 2: ");
            second = scanner.nextInt();
            for (int number : numbers) {
                if (number == second) {
                    presence = false;
                    break;
                }
            }
            if (presence)
                System.out.println("Number not found. Please try again");
        } while (presence);


        if (first != second) {
            for (int i = 0; i < numbers.length; i++) {
                if (numbers[i] == first)
                    firstIndex = i;
                else if (numbers[i] == second)
                    secondIndex = i;
            }
            System.out.println("Original Array: " + Arrays.toString(numbers));
            numbers[firstIndex] = second;
            numbers[secondIndex] = first;

            System.out.println("Swapped Array: " + Arrays.toString(numbers));
        } else {
            System.out.println("Cannot swap the same value with itself");
        }


        //task 3 - sorting the array
        // sorting in ascending order
        int length = numbers.length;
        int count = 1;

        while (count < length) {
            for (int i = count; i > 0; i--) {
                if (numbers[i] < numbers[i-1]) {
                    num1 = numbers[i];
                    num2 = numbers[i-1];
                    numbers[i] = num2;
                    numbers[i-1] = num1;
                }
            }
            count++;
        }

        System.out.println("\nSorted Array (Ascending Order): " + Arrays.toString(numbers));

        //sorting in descending order
        for (int i = numbers.length - 1; i >= 0; i--) {
            sortedArray[numbers.length - (i + 1)] = numbers[i];
        }
        System.out.println("Sorted Array (Descending Order): " + Arrays.toString(sortedArray));


        //task 4 - linear search
        System.out.print("\nEnter a number to search for: ");
        num = scanner.nextInt();

        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == num)
                index = i;
        }
        if (index >= 0) {
            System.out.println(num + " was found at index " + index);
        } else {
            System.out.println("Value not found in array");
        }

        //task 5 - binary search
        while (numbers[midpoint] != num) {
            if (num < numbers[0] || num > numbers[numbers.length - 1]) {
                System.out.println("Value not found in the array");
                found = false;
                break;
            } else {
                //handling numbers within the range that are not in the array. Preventing an infinite loop
                if (loop > (numbers.length/2 + 1)) {
                    System.out.println("Number not in array");
                    found = false;
                    break;
                }
                if (num < numbers[midpoint]) {
                    midpoint = midpoint / 2;
                    loop++;
                } else {
                    midpoint += midpoint / 2;
                    loop++;
                }
            }
        }

        if (found)
            System.out.println(num + " was found at index " + midpoint);

        scanner.close();
    }
}

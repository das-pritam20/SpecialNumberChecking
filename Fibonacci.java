/*
FibonacciSeries
Print Fibonacci Series
📄 Problem Statement:
Write a Java program to print the first 10 numbers in the Fibonacci series.

The Fibonacci series is a sequence where each number is the sum of the two preceding ones, starting from 0 and 1.

📌 Expected Fibonacci Output:
Copy
Edit
0 1 1 2 3 5 8 13 21 34
🧠 Logic:
Start with the first two numbers: 0 and 1.

For the remaining 8 numbers, use a loop to calculate each next term as:

ini
Copy
Edit
next = previous + current
✅ Functionality Requirements:
No input required from the user.

Program should print the first 10 Fibonacci numbers in a single line, separated by spaces.
*/




import java.util.Scanner;
class Fibonacci{
    static int num1 = 0;
    static int num2 = 1;
    public static void printFibonacci(int range){
        System.out.println("Fibonacci Series for the range of " + range + " is:");
        if(range < 0){
            System.out.println("Inavlid Range !");
        }
        else if(range == 0){
            System.out.print(num1);
        }
        else{
            System.out.print(num1 + " " + num2 + " ");
            int sum = 0;
            for(int count = 3; count <= range; count++){
                sum = num1 + num2;
                num1 = num2;
                num2 = sum;
                System.out.print(sum + " ");
            }
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int range = sc.nextInt();
        printFibonacci(range);
    }
}
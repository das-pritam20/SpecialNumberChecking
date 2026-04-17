/*
ArmstrongCheck
Check Armstrong Number
📄 Problem Statement:
Write a Java program to check whether a given 3-digit number is an Armstrong number or not.

📘 Definition:
A number is called an Armstrong number (also known as a narcissistic number) if the sum of the cubes of its digits equals the number itself.

For example:

153 is an Armstrong number because
1³ + 5³ + 3³ = 1 + 125 + 27 = 153

📌 Input:
A positive integer (preferably a 3-digit number).

📌 Output:
Print "Armstrong" if the number is an Armstrong number.

Otherwise, print "Not Armstrong".

🧠 Constraints:
Valid for 3-digit numbers only (100 to 999).

You may assume the input is a valid integer.
*/



import java.util.Scanner;
class Armstrong{
    public static void checkArmstrong(int number){
        int temp = number;
        int digCount = 0;
        while(temp != 0){
            temp = temp/10;
            digCount++;
        }
        if(digCount == 3){
            int sum = 0;
            int digit = 0;
            temp = number;
            while(temp != 0){
                digit = temp%10;
                sum = sum + (int)Math.pow(digit, digCount);
                temp = temp/10;
            }
            if(number == sum){
                System.out.println(number + " is Armstrong");
            }
            else{
                System.out.println(number + " is Not an Armstrong");
            }
        }
        else{
            System.out.println(number + " is not a 3 digit number.");
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        checkArmstrong(number);
    }
}
/*
PrimeInRange
Write a java program to print prime number between the given range.
Enter the start of range: 10
Enter the end of range: 20

Expected output :-

Prime numbers between 10 and 20 are:
11 13 17 19
*/


import java.util.Scanner;
class PrimeNumber{
    public static void checkPrime(int start, int end){
        System.out.println("Prime numbers between " + start + " and " + end + " are:");
        for(int itr = start; itr <= end; itr++){
            int count = 0;
            for(int i = 1; i <= itr/2; i++){
                if(itr % i == 0){
                    count++;
                }
            }
            if(count <= 1){
                    System.out.print(itr + " ");
                }
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int start = sc.nextInt();
        int end = sc.nextInt();
        checkPrime(start, end);
    }
}
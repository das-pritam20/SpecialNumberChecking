/*
PalindromeInRange
Write a java program print all palindrome numbers between a given range

Enter start of range: 100
Enter end of range: 150

Palindrome numbers between 100 and 150 are:
101 111 121 131 141
*/




import java.util.Scanner;
class Pallindrome{
    public static void checkPallindromeInRange(int start, int end){
        System.out.println("Palindrome numbers between " + start + " and " + end + " are:");
        for(int count = start; count <= end; count++){
            int temp = count;
            int rev = 0;
            int digit = 0;
            while(temp != 0){
                digit = temp % 10;
                rev = rev*10 + digit;
                temp = temp/10;
            }
            if(rev == count){
                System.out.print(count + " ");
            }
        }
    }
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        int start = s.nextInt();
        int end = s.nextInt();
        checkPallindromeInRange(start, end);
    }
}
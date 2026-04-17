/*
Question 2: Disarium Number Checker
-----------------------------------
Write a Java program with the following requirements:
- Class Name: DisariumNumber
- Create a static method: checkDisarium(int number) with return type void
- A number is called Disarium if sum of its digits powered with their positions is equal to the number itself
- Print whether the number is a Disarium number or not
*/

import java.lang.Math;
class DisariumNumber{
	public static void checkDisarium(int number){
		int temp = number;
		int sum = 0;
		int power = 1;
		int rev = 0;
		while(temp != 0){
			int digit = temp % 10;
			rev = rev*10 + digit;
			temp = temp/10;
		}
		while(rev!=0){
			sum = sum + (int)Math.pow(rev % 10,power++);
			rev = rev / 10;
		}
		if(sum == number){
			System.out.println("The number " + number + " is a Disarium Number.");
		}
		else{
			System.out.println("The number " + number + " is not a Disarium Number.");
		}
	}
	public static void main(String []args){
		checkDisarium(175);
	}
}
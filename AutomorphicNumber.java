/*
Question 3: Automorphic Number Checker
--------------------------------------
Write a Java program with the following requirements:
- Class Name: AutomorphicNumber
- Create a static method: checkAutomorphic(int number) with return type void
- A number is Automorphic if its square ends with the same digits as the number
- Print whether the number is Automorphic or not
*/

class AutomorphicNumber{
	public static void checkAutomorphic(int number){
		int square = number * number;
		if((number%10) == (square%10)){
			System.out.println(number + " is a Automorphic Number.");
		}
		else{
			System.out.println(number + " is not a Automorphic Number.");
		}
	}
	public static void main(String []args){
		checkAutomorphic(25);
	}
}
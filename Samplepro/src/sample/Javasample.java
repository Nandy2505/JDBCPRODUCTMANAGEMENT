package sample;
import java.util.Scanner;

public class Javasample {
	public static void main(String[] args) {
		Scanner obj = new Scanner(System.in);
		System.out.println("enter the details");
		String name = obj.nextLine();
		System.out.println("user name is  " + name);
		int age = obj.nextInt();
		System.out.println("user age is" + age);
		boolean isactive = obj.nextBoolean();
		System.out.println("user active is " + isactive);
		}

}

package sample;

public class Op {
	public static void main(String[] args) {
		int a = 90;
		int b = 90;
		System.out.println(a < b);
		System.out.println(a > b);
		System.out.println(a <= b);
		System.out.println(a >= b);
		System.out.println(a != b);
		System.out.println(a == b);
		
		System.out.println((a == b) && (a<b));
		System.out.println((a == b) || (a<b));
		System.out.println(!((a == b) && (a<b)));
	}

}

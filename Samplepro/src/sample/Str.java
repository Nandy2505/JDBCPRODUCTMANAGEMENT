package sample;

public class Str {
	public static void main(String[] args)
	{
		StringBuffer obj = new StringBuffer("hello");
		obj.append("world");
		StringBuffer obj1 = new StringBuffer("hlo");
		obj1.insert(1, "el");
		System.out.println(obj1);
		
		StringBuffer obj2 = new StringBuffer("hillo");
		obj2.replace(1, 2, "e");
		System.out.println(obj2);
		
		StringBuffer obj3 = new StringBuffer("heeello");
		obj3.delete(2, 4);
		System.out.println(obj3);
		
		StringBuffer obj4 = new StringBuffer("Hello");
		obj4.reverse();
		System.out.println(obj4);
		
		}
}

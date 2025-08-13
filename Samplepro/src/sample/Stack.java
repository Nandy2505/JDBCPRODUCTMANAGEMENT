package sample;
import java.util.Deque;
import java.util.LinkedList;
import java.util.TreeMap;

public class Stack {
	public static void main(String[] args) {
		Deque<String> obj = new LinkedList<String>();
		obj.add("pink");
		obj.add("purle");
		obj.add("yellow");
		obj.add("white");
		obj.add("black");
		obj.pollFirst();
		obj.pollLast();
		System.out.println(obj.peekFirst());
		System.out.println(obj.peekLast());
		
	}

}

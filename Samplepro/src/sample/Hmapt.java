package sample;
import java.util.TreeMap;

public class Hmapt {
	public static void main(String[] args) {
		TreeMap<String,String> obj = new TreeMap<String,String>();
		obj.put("5" , "7");
		obj.put("21" , "25");
		obj.put("0" , "3");
		obj.put("6" , "4");
		
		
		System.out.println(obj);
		System.out.println(obj.get("5"));
		
	}

}

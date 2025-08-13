package sample;
import java.util.LinkedHashMap;

public class Hmap {
	public static void main(String[] args) {
		LinkedHashMap<String,String> obj = new LinkedHashMap<String,String>();
		obj.put("pink" , "rose");
		obj.put("red" , "tomato");
		obj.put("yellow" , "sun");
		obj.put("green" , "tomato");
		obj.putFirst("black" , "coal");
		obj.putLast("white" , "sugar");
		obj.replace("green", "tomato" , "spinach");
		obj.remove("yellow");
		System.out.println(obj);
		System.out.println(obj.get("green"));
		
	}

}

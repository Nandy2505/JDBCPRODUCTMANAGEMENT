package sample;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
public class Dandt {
	public static void main(String[] args) {
		LocalTime obj = LocalTime.now();
		System.out.println(obj);
		
		LocalDate obj1 = LocalDate.now();
		System.out.println(obj1);
		
		LocalDateTime obj3 = LocalDateTime.now();
		System.out.println(obj3);
		System.out.println(obj3.getDayOfMonth());
		System.out.println(obj3.getDayOfYear());
		System.out.println(obj3.getHour());
		System.out.println(obj3.getMinute());
		System.out.println(obj3.getSecond());
		
	}

}

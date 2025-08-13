package sample;

public class Kotak implements Banks {
	
	public void savings() {
		System.out.println("savings acc");	
		}
        public void salary() {
        	System.out.println("salary acc");
        }
        public static void main(String[] args) {
        	Kotak obj = new Kotak();
        	obj.salary();
        	obj.savings();
        }
}

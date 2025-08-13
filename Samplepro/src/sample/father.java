package sample;

public class father extends grandfather {
	public void busniess() {
		System.out.println("textile");
	}
	public void income() {
		System.out.println("200000");
	}
	public static void main(String[] args) {
		father obj = new father();
		obj.busniess();
		obj.income();
		obj.property();
		
		
	}

}

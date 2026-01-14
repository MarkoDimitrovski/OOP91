package oop91;

public class OOP91 {
	public static int Min(int n1, int n2) {
		int min;
		if (n1<n2) {
			min=n1;
		}
		else {
			min=n2;
		}
		return min;
	}
	
	 
	public static void main(String[] args) {
		System.out.println("Minimumot e: "+Min(5,6));
	}


}

package array;
import java.util.Scanner;

public class cities {
	public static void main(String[] args) {
	 Citiesname();
	}
	static void Citiesname() {
	    
		String name[]=new String[6];
		Scanner src=new Scanner (System.in);
		for (int i=0; i<name.length;i++) {
			System.out.println("enter the name of the cities");
		name[i]=src.nextLine(); 
		
	
		}
		System.out.println("The books are");
		for (int i=0;i<name.length;i++) {
		System.out.println(name[i]);
	}
}
}

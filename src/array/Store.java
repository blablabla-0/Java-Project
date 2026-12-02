package array;
import java.util.Scanner;

public class Store {
	public static void main(String[] args) {
		price();
	}
static void price() {
	int pp[]= new int[10];
int sum=0;
	Scanner src= new Scanner(System.in);
	         for(int i=0; i<pp.length; i++) {
	        	 System.out.println("enter price of the books");
	        	 pp[i]=src.nextInt();
	        	 sum+=pp[i];
	        	 
	         }
	         double avg=sum/10;
	         System.out.println("the average of 10 books is "+avg);
	         
}
}

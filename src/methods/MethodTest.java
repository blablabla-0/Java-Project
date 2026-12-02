package methods;

public class MethodTest {
	public static void main(String[] args) {
		//add();
		printTable(10);
	//	int x= getsumof1to100();
//		System.out.println("sum of 100"+x);
		
		System.out.println("the smallest is "+getsmallest( 5, 5));
	}
//1. no return type with no arguments
	static void add() {
		int a=2;
		int v=21;
		int s= a+v;
			System.out.println("sum="+s);
		
	}
	//2 no return type with arguments
	 static void printTable(int n) {
		for(int i=1; i<=10;i++) {
			System.out.println(n+"x"+i+"="+(n*i));}//9 x1=8
		}
		//3. return type with arguments
		 static int getsumof1to100(){
			 int s=0;
			  for (int i=1;i<=100;i++) {
				  s+=i;
			  }
			 
		 return s;
		
	}
		 //4. return type with arguments
		 static int getsmallest(int x, int y) {
			 return (x<y)?x:y;
		 }
		
}

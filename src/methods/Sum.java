package methods;

public class Sum {
	static int sum1to10() {
		int s=0;
		for(int i=1;i<=10;i++) {
			s+=i;
		}
		return s;
	}
public static void main(String[] args) {
	int total=sum1to10();
	System.out.println("total is "+total);
}
}

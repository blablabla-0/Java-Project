package methods;

import java.util.Scanner;

public class GetArea {
public static void main(String[] args) {
	
	//int ar=area();
//System.out.println("the area is "+ar);
	//volume();
	int vol=Anothervolume();
	System.out.println("volume is"+vol);
	
}

static int area () {
	
	int a=1;
	int b=2;
	
	int ar=a*b;
	return ar;	
}
static void volume() {
	int h=10;
	int myArea=area();
	int Volume=myArea*h;
	System.out.println("the volume is "+Volume);
}
static int Anothervolume() {
	int h;
	int myArea=area();
	Scanner n =new Scanner(System.in);
    System.out.println("enter a value for h");
	h=n.nextInt();
	int Volume=myArea*h;
System.out.println("="+Volume);
	return Volume;
	
	
	
	sc.close();
}

}

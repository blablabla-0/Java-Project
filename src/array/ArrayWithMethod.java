package array;

import java.util.Arrays;

public class ArrayWithMethod {
	/*
	 * #Array as arguments return_type method_name(data_type[]array){
	 * 
	 * }
	 * 
	 * #Array as return type
	 * data_type[] method_name(){
	 * return array;
	 * }
	 */
  public static void main(String[] args) {
//	int []data= {2,343,3,2,3,13,33};
//	sum(data);
	  int[]onums=oddnums();
	  System.out.println(Arrays.toString(onums));
}
  //array as argument
  static void sum(int[]Values) {
	  int s=0;
	  for (int x:Values) {
		  s+=x;
	
	  }
	  System.out.println("Total = "+s);
  }
  //array as a return type
  static int[] oddnums(){
	  int []odds=new int[50];
	  int j=0;
	  for (int i=1; i<100;i++) {
	  if (i%2 !=0) {
		  odds [j]=i;
		  j++;
	  }
	  
  }
	  return odds;
	  
  }
}

package input;

public class DataType {
	/*
	 * --------------Data Types----------------
	 * 1.primitive:
	 *   a.byte
	 *   b.short
	 *   c.int
	 *   d.long
	 *   e.float
	 *   f.double
	 *   g.char
	 *   h.boolean
	 * 2.non-primitive
	 *   a.String
	 *   b.Array
	 *   c.Classes
	 *   d.Collection
	 *   e.Date
	 *   f.Enum  
	 * 
	 */
	public static void main(String[] args) {
		System.out.println("Byte="+Byte.SIZE+""+Byte.MIN_VALUE);
		int a=1;
		Integer K=a;//auto boxing
		//K.  // we can use k. to find different methods
		
		
		
		Double p=321.323;
		double r=p;//auto un-boxing
		//p.   // we can use p. to find different methods
		System.out.println(Integer.toBinaryString(1000));
		System.out.println(Integer.toOctalString(90000));
		System.out.println(Integer.toHexString(9999));
		
		
		
		
		
		
	}

}

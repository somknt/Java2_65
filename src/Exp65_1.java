
public class Exp65_1 {
	public static void main(String[] args) {
		
		int num = 10;
		System.out.println("num:" + num );
		
		Integer obj = new Integer(10);
		System.out.println("obj:" + obj);
		
		Integer objNum = new Integer(num);
		System.out.println("objNum" + objNum);
		
		Integer intNum1 = Integer.valueOf(15);
		System.out.println("intNum1:" + intNum1);
		
		Integer intNum2 = Integer.valueOf("15");
		System.out.println("intNum2:" + intNum2);
		
		int intNum3 = intNum1.intValue();
		System.out.println("intNum3:" + intNum3);
		
		Integer intNum4 = 18;
		System.out.println("intNum4:" + intNum4);
		
		int intNum5 = intNum4;
		System.out.println("intNum5:" + intNum5);
		
		Integer i = 30;
		Double objDouble = Double.valueOf( i.intValue());
		System.out.println("objDouble" + objDouble);
		
		Double objDouble = Double.valueOf(12.7);
		Integer objInteger = 
	}
}

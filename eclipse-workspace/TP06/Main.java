
public class Main {

public static <T> void swap(T[] array, int i, int j) {
		
	if(array==null) {
		
			throw new IllegalArgumentException("\"Array is empty...\"");}
		
	if(i<0|| j<0 || i>=array.length||j>=array.length)
		{
		throw new IndexOutOfBoundsException("Array out of bound ");
}
		
	T tmp = array[i];	
	array[i]=array[j];
	array[j]= tmp;
	System.out.print("{");

	for(int k = 0 ; k<array.length;k++)
	{
		
		System.out.print(array[k]);
		if(k!=array.length-1)
		System.out.print(",");
	}
	System.out.print("}");
	
	}
	
	
	
	
	
	

	public static void main(String[] args) {
	Integer[] intArray = {1,2,3,4,5};
	swap(intArray,1,3);
		
	String[] strArray = {"A", "B", "C", "D", "E"};
	swap(strArray, 0, 4);
	
	
	try {swap(intArray,-2,5);
		
	}
	
	catch(Exception i){
		System.out.println("\n"+i.getMessage());
	}
	}

}

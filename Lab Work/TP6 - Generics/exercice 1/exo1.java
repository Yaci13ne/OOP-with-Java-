package tp6;
import java.util.*;
public class exo1 {
	
	public static <T> void swap  (T[] array,int v1,int v2){
		T tmp = array[v1];
		array[v1]=array[v2];
		array[v2]=tmp;
		
		
	}
	
	
	
	
	
	
	

	public static void main(String[] args) {
		Integer[] intArray = {1, 2, 3, 4, 5}; 
		swap(intArray, 1, 3); 
		
		
		String[] strArray = {"A", "B", "C", "D", "E"}; 
		swap(strArray, 0, 4); // Résultat attendu: {"E", "B", "C", "D", "A"}
		for(int i =0 ; i< intArray.length ;i++)
		{		System.out.print(strArray[i]);
		}
	}

}

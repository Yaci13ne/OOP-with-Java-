
public class VowelCheck {  
static int flag = 0;
  public static void checkVowels(String s) throws NoVowelsException {
	 String Alphabet ="aeuioAEUIO";
		 for(char i : s.toCharArray() )
		 {
			 if(Alphabet.contains(String.valueOf(i)))
				 
			  flag = 1;
				  
		 }
	  
  
  if(flag==1) {
	  
	throw new NoVowelsException("Exception ERROR,there exist a vowel");
  }}
	
	

public static void main(String[] args) {
	String s = "hello";
	try {
		checkVowels(s);	
	}
	
catch(NoVowelsException i) {
	System.out.println(i.getMessage());	
}

}
}


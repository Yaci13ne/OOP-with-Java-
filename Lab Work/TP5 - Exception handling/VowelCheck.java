
// Classe principale
public class VowelCheck {

    public static void checkVowels(String input) throws NoVowelsException {
        String vowels = "aeiouAEIOU";
        boolean hasVowel = false;

        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);
            if (vowels.contains(String.valueOf(ch))) {
                hasVowel = true;
                break;
            }
        }

        if (!hasVowel) {
            throw new NoVowelsException("La chaîne ne contient aucune voyelle.");
        }
    }
	
 
	public static void main(String[] args)
	{
String s= "gll";
		try {
			
			checkVowels(s);
			
		}
		catch(NoVowelsException e)
		{
			
			
			System.out.println(e.getMessage());
		}
		
		
		
		
			}
	
}

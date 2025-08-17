
public class VowelCheck {

	
	public void checkVowels(String s) throws NoVowelsException 
	{String v ="aeuioAEUIO";
	int flag =0;
		for(int i = 0 ; i<s.length() ; i++)
		{
			for(int j=0 ; j<v.length();j++)
			{
				if(v.charAt(j)== s.charAt(i)) {
			flag = 1;
				
			}
			}}
		
		
		if(flag == 0)
			 throw new NoVowelsException("no vowel here");
}}

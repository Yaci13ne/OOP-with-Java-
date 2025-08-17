
public class Principale {
	public static void main(String []args)
	{
		Garage g1 = new Garage();
		VoitureFamiliale v1 = new VoitureFamiliale("honda",2010);
		VoitureDeSport v2 = new VoitureDeSport("supra",2024);

		g1.ajouter(v1);
		g1.ajouter(v2);
		g1.afficher();
	
	
		
		
		
		
		
	}
	
	
	
}

import java.util.*;
public class Repertoire implements AbstractFile{
 String nom;
 Retrait retrait;
 ArrayList<AbstractFile> fichiers =new ArrayList<>();
	
 
 
 
	void ajouter(AbstractFile f)
	{
		fichiers.add(f);
		
	}
	
	@Override
	public void Afficher() {
		
		
	}

}

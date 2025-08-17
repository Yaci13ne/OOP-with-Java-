
class Vidéothèque{
Video videos[]=new Video[10];
int nombreVideos;
// Ajout de vidéos dans l’objet videos

void ajouter (Video v){
videos[nombreVideos++] = v;
}

// Cette méthode n’affiche que des films. Utilisez l’opérateur instanceof pour
// vérifier qu’un objet o est une instance de Film (o instanceof Film)
void listerFilm() {
for(int i = 0 ; i< nombreVideos ; i++)
{
	if(videos[i] instanceof Film)
	{
		System.out.println(videos[i]);
	}
	
	
}
}
}



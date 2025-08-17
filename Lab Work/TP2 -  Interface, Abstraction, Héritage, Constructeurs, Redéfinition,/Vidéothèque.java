 
 
class Vidéothèque{ 
Video videos[]=new Video[10]; 
int nombreVideos=0; 
 
void ajouter (Video v){ 
  videos[nombreVideos++] = v;
} 
 
   
 
void listerFilm() { 
        for(Object o : videos)
        {
        	if(o instanceof Film)
        	{
        		System.out.println(o.toString());
        		
        	}
        	
        }
    } 
}
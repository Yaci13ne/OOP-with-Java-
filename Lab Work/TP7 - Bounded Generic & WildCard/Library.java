import java.util.ArrayList;
import java.util.List;

public class Library<T extends Media> {

    private List<T> mediaList = new ArrayList<>();


 
    
	public void addMedia (T media) {
		mediaList.add(media);
		
	}
	
	
    public T retrieveLast() {
        if (!mediaList.isEmpty()) {
            return mediaList.get(mediaList.size() - 1);
        }
        return null; // ou lever une exception si souhaité
    }
}

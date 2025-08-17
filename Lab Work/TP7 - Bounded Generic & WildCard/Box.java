
public class Box <T> {
private T content;

public boolean isEmpty() {
    return this.content == null;
}

public Object getContentType() {
	// TODO Auto-generated method stub
	return content.getClass() ;
}

public Object getContent() {
	// TODO Auto-generated method stub
	return content;
}

public void setContent(T content
) {
	this.content= content;	
}
}

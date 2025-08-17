package tp6;

public class ass <T extends Number>{
	T ex;
	
	ass(T ex)
	{
		this.ex = ex;
	}

	@Override
	public String toString() {
		return "ass [ex=" + ex + "]";
	}

}


public class date {
 private int dd;
 private int mm;
 private int year;
 
 date(int dd, int mm , int year)
 {
	 this.dd= dd;
	 this.mm=mm;
	 this.year = year;
	 
 }

public int getDd() {
	return dd;
}

public void setDd(int dd) {
	this.dd = dd;
}

public int getMm() {
	return mm;
}

public void setMm(int mm) {
	this.mm = mm;
}

public int getYear() {
	return year;
}

public void setYear(int year) {
	this.year = year;
}


public String toString() {
	return "date : dd=" + dd + ", mm=" + mm + ", year=" + year + "   ";
}
 


 
 
}

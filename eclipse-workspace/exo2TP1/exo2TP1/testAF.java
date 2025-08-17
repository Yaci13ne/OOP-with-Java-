package exo2TP1;



public class testAF {

	public static void main(String[] args) {
		System.out.println("__p1_______");
		Salarié p1 = new Salarié("ahmed",15000);
			p1.afficher();	
			System.out.println("__modification p1_______");
				p1.modifie("ali", 3);
					p1.afficher();
					
					
System.out.println("__p2_________");


	Salarié p2 = new Salarié("med",2,30000);
			p2.afficher();
			
System.out.println("______p3__________");
Salarié p3 = new Salarié("omar",4,20000);
		p3.afficher();
		
		
		
		System.out.println("______p4__________");
Personne p4 = new Salarié("taha",1,15050);
    	p4.afficher();

    	
    	System.out.println("**************Tableau*******************");
    	Personne[] pArr = {p1, p2, p3,p4};
    	
    	for(int i = 0 ; i< pArr.length;i++)
    	{
    		if(pArr[i] instanceof Personne)
    		{
    			
    		pArr[i].afficher();
    		}
    	}
    	
    	}


}

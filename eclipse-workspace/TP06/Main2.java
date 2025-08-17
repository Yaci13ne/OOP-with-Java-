import java.util.*;








public class Main2 {
	public static <T> int findFirstOccurrence(List<T> list, T cible) {
	    if (list == null || list.isEmpty()) {
	        return -1;
	    }
	    for (int i = 0; i < list.size(); i++) {
	        if (list.get(i).equals(cible)) {
	            return i;
	        }
	    }
	    return -1;
	}

	
	    public static <T> int equals(List<T> list, T cible) {
	      
	        if (list == null ) return -1;
	        
	        for(int i=0 ; i< list.size();i++)
	        {
	        	  if (list.get(i).equals(cible)) {
	  	            return i;
	  	        }
	        	
	        }
	        return -1;
	 }

	
	    
	    
	public static void main(String[] args) {
	    Scanner scanner = new Scanner(System.in);
		List<Integer> intList = Arrays.asList(1, 2, 3, 4, 3, 5);
        	System.out.print("Entrez un nombre à rechercher : ");
        		int cibleInt = scanner.nextInt();
        			int i = findFirstOccurrence(intList, cibleInt);
        				System.out.println("Première occurrence de " + cibleInt+ " : " + i);	
        /********************************************************************************/
        List<String> strList = Arrays.asList("pomme", "banane", "orange", "banane");
        	scanner.nextLine(); 
        		System.out.print("Entrez un mot à rechercher : ");
        			String cibleStr = scanner.nextLine();
        				int j = findFirstOccurrence(strList, cibleStr);
        					System.out.println("Première occurrence de \"" + cibleStr + "\" : " + j);
        					
  List<Integer> aL = null ;
  int flag;
  int e;
  do {System.out.println("add : ");
  e= scanner.nextInt();
	  aL.add(e);
	  
	  System.out.println("Enter 0 to skip adding elements");
	  flag= scanner.nextInt();
  }while (flag!=0);
     
  
 Etudiant et1 = new Etudiant("samir",19);
 Etudiant et2 = new Etudiant("amir",17);
 Etudiant et3 = new Etudiant("mir",22);
 List<Etudiant> Le = null;
 Le.add(et1);Le.add(et2); Le.add(et3);
 
 
 String nom = "amir";
  int k= equals(Le,nom);
        					
	}}


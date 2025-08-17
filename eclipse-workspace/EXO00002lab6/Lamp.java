
public class Lamp {

	private static int LampStat;
	
	
	
	public static void set_Lamp(int switchVal) {
		LampStat = switchVal;
	}
	public void get_Lamp()
	{  if(LampStat==1)
		System.out.println("ON");
	else if (LampStat==0)
	System.out.println("OFF");
	
	
	}
	
	
	
	
	
	
	
}

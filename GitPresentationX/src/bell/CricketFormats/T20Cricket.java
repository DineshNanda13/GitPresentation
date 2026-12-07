package bell.CricketFormats;

public class T20Cricket extends OdiCricket{
	
	public static void t20CricketFormat() {
		System.out.println("A T20 cricket match lasts for 3-4 hours");
	}
	public static void main(String[] args) {
		OdiCricket odi_T20Cricket = new T20Cricket();
		odi_T20Cricket.testCricketFormat();
		odi_T20Cricket.odiCricketFormat();
		t20CricketFormat();
		odi_T20Cricket.noBallRule();
		
	}
}

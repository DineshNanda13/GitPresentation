package bell.CricketFormats;

public class OdiCricket extends TestCricket{
	
	public void odiCricketFormat() {
		System.out.println("An ODI cricket match goes for a full day");
	}
	public void noBallRule() {
		System.out.println("There is a free hit in both ODI and a T20 match");
	}
	public void cricketResults() {
		System.out.println("Win, lose & no draw is possible in Odi & T20");
	}
	public void ballColor() {
		super.ballColor();
		System.out.println("In ODI or T20 cricket, the color of the ball is white");
	}
	

	public static void main(String[] args) {}

}

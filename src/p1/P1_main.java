package p1;

public class P1_main {
	public static void main(String[] args) {
		Betrag a = new Betrag(12, 160);
		Betrag b = new Betrag(10, 480);
		Betrag summeVonAB = summe(a, b);
		System.out.println("Euro: " + summeVonAB.getEuro());
		System.out.println("Cent: " + summeVonAB.getCent());
	}
	
	public static Betrag summe(Betrag a, Betrag b) {
		Betrag c = new Betrag(0, 0);
		c.setEuro(a.getEuro() + b.getEuro());
		c.setCent(a.getCent() + b.getCent());
		return c;
	}
}

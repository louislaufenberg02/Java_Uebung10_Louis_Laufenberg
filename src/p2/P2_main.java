package p2;

public class P2_main {
	public static void main(String[] args) {
		Editable a = new String2("abc");
		a.addPrefix("123");
		a.addPostfix("!");
		System.out.println(a.toString());
	}
}

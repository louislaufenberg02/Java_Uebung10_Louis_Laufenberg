package p2;

public class String2 implements Editable {
	private String meinString;
	
	public String2(String s) {
		this.meinString = s;
	}
	
	public void addPrefix(String s) {
		this.meinString = s + meinString;
	}
	
	public void addPostfix(String s) {
		this.meinString = meinString + s;
	}
	
	public String toString() {
		return meinString;
	} 
}

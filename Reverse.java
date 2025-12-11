package String;

public class Reverse {

	public static void main(String[] args) {
		String myStr = "Hello";
		String result = "";
		StringBuffer res = new StringBuffer(myStr);
		res.reverse();
		
		System.out.println(res);

	}

}

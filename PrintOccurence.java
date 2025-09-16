import java.util.*;
class PrintOccurence {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter String");
		String str = sc.nextLine();

		for(int i=0; i<str.length(); i++) {
			int count = 0;
			char ch = str.charAt(i);

			for(int j=0; j<str.length();j++) {
				if(str.charAt(i) == str.charAt(j)) {
					count++;
				}
			}

			if(str.indexOf(ch) == i) {
				System.out.println(ch + ":" + count);
			}
		}
	}
}

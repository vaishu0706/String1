import java.util.*;
class RemoveCharacter {

	public static String PrintDuplicates(String str,char ch) {
		
		String result = "";
		for(int i=0; i<str.length(); i++) {
			if(str.charAt(i)!=ch) {
				result += str.charAt(i);
			}
			}
		
		return result;
	}

	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter String");
		String str = sc.nextLine();

		System.out.println("Enter char to remove");
		char ch = sc.next().charAt(0);

		System.out.println(PrintDuplicates(str,ch));
	}
}

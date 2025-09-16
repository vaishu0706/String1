import java.util.*;
class LastNonRepeated {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter String");
		String str = sc.nextLine();

		boolean found = false ;
		for(int i=str.length()-1; i>=0; i--) {
			char ch = str.charAt(i);
			boolean repeated = false;

			for(int j=0; j<str.length(); j++) {
			
				if(i!=j && ch==str.charAt(j)) {
					repeated = true;
					break;
				}
			}

			if(repeated == false) {
				System.out.println("Last Non Repeated Occur  " + ch);
				found = true;
				break;
			}
		}
		if(found == false) {
			System.out.println("Not Found");
		}
	}
}

import java.util.*;
class FirstNonRepeated {
	public static void main(String[]args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter String");
		String str = sc.nextLine();
		
		boolean found = false;

		for(int i=0; i<str.length(); i++) {
			char ch = str.charAt(i);
			boolean repeated = false;

			for(int j=0; j<str.length(); j++) {
				
				if(i!=j && str.charAt(j)==ch) {
					repeated = true;
					break;
				}
			}
			
			if(!repeated) {
				System.out.println("First Non Repeated character : " + ch);
				found = true;
				break;
			}
		}
		if(!found) {
			System.out.println("Not found");
		}

		
	}
}

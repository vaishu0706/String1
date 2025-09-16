import java.util.*;
class HighestOccurCharacter {

	public static String PrintDuplicates(String str) {
	
		int max = 0;	
		String result = "";
		for(int i=0; i<str.length(); i++) {
			int count = 1;
			if(str.charAt(i) != ' ') {
				
				for(int j=i+1; j<str.length(); j++){
					if(str.charAt(i) == str.charAt(j) && (i!=j)) {
						count++;
					}
				}

				if(max<count) {
					max = count;
					result += str.charAt(i);
				}
			}
		}
		return result;
	}

	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter String");
		String str = sc.nextLine();

		System.out.println(PrintDuplicates(str));
	}
}

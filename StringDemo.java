//String comparision
import java.util.Scanner;
public class StringDemo {
	public static void main(String args[]) {
			String str1 = "Ramesh"; //It stored in pool and str1 points to the Ramesh
			String str2 = "Ramesh"; //It points to Ramesh which is already created 
			String str3 = "Ram";
			String str4 = "esh";
			String str5 = str3 + str4;		//Anyhow we can't create a string same as existing string
			String str6 = new String("Ramesh"); // it will store in dynamically allocated memory which is heap
			if(str1 == str2) {
				System.out.println("same");
			}
			else {
				System.out.println("not same");
			}
				if(str1 == str6) {
					System.out.println("equal");
				}
				else {
					System.out.println("not equal");
				}
				if(str1.equals(str6)) {
					System.out.println("equal content");
				}
					// intern() used to push the string from heap to pool
				str6 = str6.intern();
				if(str1 == str6) {
					System.out.println("equal after push");
				}
				else {
					System.out.println("not equal");
				}
	}
}	
				
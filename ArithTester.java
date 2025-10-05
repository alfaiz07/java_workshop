import java.util.Scanner;
public class ArithTester {
	public static int add(int a, int b) {
		return a + b;
			}
		public static void main(String args[]){
			/*int c = add(10, 20);
				c = add(c, 30);
				System.out.println(c);*/
					Scanner sc = new Scanner(System.in);
					System.out.println("Enter the number a :");
					int a = sc.nextInt();
					System.out.println("Enter the number b :");
					int b = sc.nextInt();
					int c = add(a, b);
					System.out.println(c);
					sc.close();
		}
	}
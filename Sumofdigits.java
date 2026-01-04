//sum of digits using class and methods
import java.util.Scanner;
class Sum{
	int result(int num) {
		int count=0;
		for (int i=0;i<=num;i++) {
			int rem = num%10;
			count+=rem;
			num /=10;
		}
		return count;
	}
}

public class Sumofdigits {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int num = sc.nextInt();
		Sum s1 = new Sum();
		int sumofdigit = s1.result(num);
		System.out.print(sumofdigit);
sc.close();
	}

}
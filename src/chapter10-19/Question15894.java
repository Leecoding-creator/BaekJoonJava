
import java.util.Scanner;
import java.math.BigInteger;

class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		BigInteger num = sc.nextBigInteger();
		
		System.out.println(num.multiply(BigInteger.valueOf(4)));
		sc.close();
	}
}

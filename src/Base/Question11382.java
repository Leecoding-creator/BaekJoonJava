import java.util.Scanner;

class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		long A=sc.nextLong(), B=sc.nextLong(), C=sc.nextLong();
		//(1 ≤ A, B, C ≤ 10^12)
		System.out.println(A+B+C);
		sc.close();
	}
}

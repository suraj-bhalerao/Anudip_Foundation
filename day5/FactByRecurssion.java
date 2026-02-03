package day5;

public class FactByRecurssion {
	public static int rec(int n) {
		if (n == 0 || n == 1)
			return 1;
		else
			return n * rec(n - 1);
	}

	public static void main(String[] args) {
		FactByRecurssion a = new FactByRecurssion();
		System.out.println(a.rec(10));
	}

}

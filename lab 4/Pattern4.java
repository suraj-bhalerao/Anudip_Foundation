/*Pattern - 04

1 2 3 4 5
1 2 3 4 
1 2 3
1 2
1
 
 * */
package practical.no4;

public class Pattern4 {
	public static void main(String[] args) {
		int n = 5, i, j;
		for (i = n; i >= 1; i--) {
			for (j = 1; j <= i; j++) {
				System.out.print(j + " ");
			}
			System.out.println();
		}
	}
}

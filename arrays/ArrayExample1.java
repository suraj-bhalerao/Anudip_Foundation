package arrays;

public class ArrayExample1 {
	public static void main(String[] args) {
		int rollNum = 10;
		int[] allRollNum = new int[5];
		/*
		 * Arrays is an object of fixed size used to store a group of object or values
		 * of the same datatype
		 * 
		 * Points to remember: 1) Size is fixed. We cannot add more than size at
		 * runtime. 2) Arrays accepts all data of the same datatype 3) All members have
		 * indexes starting from 0 to length - 1 . 4)
		 * 
		 */
		allRollNum[0] = 100;
		allRollNum[1] = 180;
		allRollNum[2] = 160;
		allRollNum[3] = 150;
		allRollNum[4] = 101;
		for (int i = 0; i < allRollNum.length; i++)
			System.out.println(allRollNum[i]);
	}
}

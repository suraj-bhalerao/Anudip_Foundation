package collections.List.ArrayList;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

public class StudentTest {
	public static void main(String[] args) {
		ArrayList<Student> slist = new ArrayList<Student>();
		slist.add(new Student(1, "Suraj", "bhaleraosurajsa@gmail.com", 55.55, 25));
		slist.add(new Student(8, "Pramod", "abc@gmail.com", 98.50, 22));
		slist.add(new Student(5, "Akash", "aks@gmail.com", 48.60, 27));
		slist.add(new Student(9, "Aditya", "adi@gmail.com", 65.80, 26));

		Collections.sort(slist, new CompareStudentName());
		System.out.println("\n Sorted By Name \n" + slist);

		Collections.sort(slist, new CompareStudentId());
		System.out.println("\n Sorted By Id \n" + slist);

		Collections.sort(slist, new CompareStudentMarks());
		System.out.println("\n Sorted By Marks \n" + slist);
	}
}

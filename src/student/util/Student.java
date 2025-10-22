package student.util;

public class Student {

	String name;
	int score;
	static String university = "人間環境大学";
	static int count = 0;
	
	void showInfo() {
		System.out.println(name + "さんの点数は" + score + "点です");
	}
	
	Student() {
		count++;
	}
}

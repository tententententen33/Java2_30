package student.util;

public class Main {

	public static void main(String[] args) {

		Student s1 = new Student();
		s1.name = "太郎";
		s1.score = 85;
		
		Student s2 = new Student();
		s2.name  = "花子";
		s2.score = 92;
		
		System.out.println(s1.name + "さんの大学:" + Student.university);
		System.out.println(s2.name + "さんの大学:" + Student.university);
		Student.university = "NEO 人間環境大学マーク Ⅱ";
		System.out.println(s1.name + "さんの大学:" + Student.university);
		System.out.println(s2.name + "さんの大学:" + Student.university);
		System.out.println("現在の学生数:" + Student.count + "人");
	}

}

public class Program {
		public static void main(String[] args){
		Student student1 = new Student("Wahl", "Frederic", 19);
		Student student2 = new Student("Wahl", "Frederic", 19);
		Student student3 = new Student("Wahl", "John", 19);
		Student student4 = new Student("Wahl", "Frederic", 19);
		Student student5 = new Student("Wahl", "Frederic", 19);
		Student student6 = new Student("Wahl", "Frederic", 19);
		Student student7 = new Student("Wahl", "Frederic", 19);
		Student student8 = new Student("Wahl", "Frederic", 19);
		Student student9 = new Student("Wahl", "Frederic", 19);
		Student student10 = new Student("Wahl", "Frederic", 19);
		
		Student[] students = new Student[10];

		for (int i = 0; i < students.length; i++) {
			students[i] = new Student("Wahl", "Frederic", 123);
		}
		Course course = new Course("abc");
		course.addStudents(students);

		Student[] enrolled = course.getStudents();
        for (int i = 0; i < enrolled.length; i++) {
            if (enrolled[i] != null) {
                System.out.println(enrolled[i].getFirstName() + " " + enrolled[i].getName());
            }
        }
		/*
		if (students[0].hasSameName(students[1])) {
			System.out.println("Students " + students[0].getFirstName() + " " + students[0].getName() + " and " + students[1].getFirstName() + " " + students[1].getName() + " have the same name.");			
		}
		if (!student1.hasSameName(student2)) {
			System.out.println("Students " + student1.getFirstName() + " " + student1.getName() + " and " + student2.getFirstName() + " " + student2.getName() + " have NOT the same name.");			
		}
		System.out.println(student1.getFirstName() + " " + student1.getName());
		*/
		/* 
		if (Student.haveSameName(student4, student5)) {
			System.out.println("Students " + student4.getFirstName() + " " + student4.getName() + " and " + student5.getFirstName() + " " + student5.getName() + " have the same name.");
		}
		*/
	}
}

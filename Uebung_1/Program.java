public class Program {
		public static void main(String[] args){
		Student student1 = new Student("Wahl", "Frederic", 19);
		Student student2 = new Student("Wahl", "Frederic", 19);
		Student student3 = new Student("Wahl", "Frederic", 19);
		Student student4 = new Student("Wahl", "Frederic", 19);
		Student student5 = new Student("Wahl", "Frederic", 19);
		Student student6 = new Student("Wahl", "Frederic", 19);
		Student student7 = new Student("Wahl", "Frederic", 19);
		Student student8 = new Student("Wahl", "Frederic", 19);
		Student student9 = new Student("Wahl", "Frederic", 19);
		Student student10 = new Student("Wahl", "Frederic", 19);
		
		
		Course course = new Course();
		
		course.addStudents(student1, student2, student3, student4, student5, student6, student7, student8, student9, student10);


		System.out.println(student1.getFirstName() + " " + student1.getName());

	}
}

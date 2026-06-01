public class Course {

	private String name;


	Student[] students = new Student[10];

	public void addStudents(Student[] newStudents){
		int i = 0;
		while (i < newStudents.length && i < this.students.length) {
			this.students[i] = newStudents[i];
			i++;
		}
	}

	public Course(String name) {
    	this.name = name;
	}

	public Student[] getStudents() {
        return students;
    }

	public String getName(){
		return this.name;
	}
}

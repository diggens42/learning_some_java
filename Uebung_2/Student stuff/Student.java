public class Student {
	private String name;
	private String firstName;
	private String address;
	private String phoneNumber;
	private String email;
	private int studentId;
	private int age;

	public Student(String name, String firstName, int studentId){
		this.name = name;
		this.firstName = firstName;
		this.studentId = studentId;
	}

	public boolean hasSameName(Student student){
		if (this.name == student.name && this.firstName == student.firstName) {
			return (true);
		} else {
			return (false);
		}
	}

	public static boolean haveSameName(Student student1, Student student2) {
		if (student1.hasSameName(student2)) {
			return (true);
		} else {
			return (false);
		}
	}

	public void setName(String name){
		this.name = name;
	}

	public void setFirstName(String firstName){
		this.firstName = firstName;
	}

	public void setAdress(String address){
		this.address = address;
	}

	public void setPhoneNumber(String phoneNumber){
		this.phoneNumber = phoneNumber;
	}

	public void setEmail(String email){
		this.email = email;
	}

	public void setStudentId(int studentId){
		this.studentId = studentId;
	}

	public void setAge(int age){
		this.age = age;
	}

	public String getName(){
		return this.name;
	}

	public String getFirstName(){
		return this.firstName;
	}

	public String getAdress(){
		return this.address;
	}

	public String getPhoneNumber(){
		return this.phoneNumber;
	}

	public String getEmail(){
		return this.email;
	}

	public int getStudentId(){
		return this.studentId;
	}

	public int getAge(){
		return this.age;
	}

}
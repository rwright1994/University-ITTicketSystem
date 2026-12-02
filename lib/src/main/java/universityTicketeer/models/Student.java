package universityTicketeer.models;

public class Student extends User{
	
	private boolean isEnrolled;
	
	public Student(String userID, String firstName, String lastName) {
		super(userID, firstName, lastName);
		this.isEnrolled = true;
	}
	
	public boolean getEnrollmentStatus() {
		return this.isEnrolled;
	}
	
	public void changeEnrollmentStatus() {
		this.isEnrolled = !this.isEnrolled;
	}
	
	
}

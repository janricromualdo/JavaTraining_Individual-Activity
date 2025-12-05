/**
 * 
 */
package ph.com.bpi.dec01;
import java.util.Scanner;

/**
 * 
 */
public class GroupProj1 {

	/**
	 * @param args
	 */
	
	static String studentName;
	static String studentID;
	static int numSubjects;
	static double[] grades;
	static double totGrades;
	static double average;
	static String status;
	static boolean isComputed;
	static Scanner input = new Scanner(System.in);
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//* group activity
		isComputed = false;
		String choice="";
		do {
		MainMenu();
		choice = input.next();
		switch(choice) {
		case "A":
			AddStudent(); 
			break;
		case "B":
			ComputeAve(); break; 
		case "C":
			DisplayInfo(); break;
		case "D":
			System.exit(0);
		default:
			System.out.println("Invalid choice");
		}
		}while(choice != "D");
		input.close();
	}
	
	//* Main Menu option
	public static void MainMenu() {
		System.out.println("===== STUDENT GRADING SYSTEM ===== ");
		System.out.println("A - Add Student Information");
		System.out.println("B - Compute Student Average");
		System.out.println("C - Display Student Information");
		System.out.println("D - Exit");
		System.out.print("Enter your choice: ");
	}
	
	//*Add Student Information
	public static void AddStudent() {
		studentName = null;
		studentID = null;
		numSubjects = 0;
		totGrades = 0;
		average = 0;
		System.out.println("===== ENTER STUDENT DATA ===== ");
		System.out.print("Enter Student Name: ");
		input.nextLine();
        studentName = input.nextLine();

        System.out.print("Enter Student ID: ");
        studentID = input.nextLine();
        
        System.out.print("Enter number of subjects: ");
        numSubjects = input.nextInt();
        
        grades = new double[numSubjects];
        
        int i = 0;
        
        if(numSubjects > 1) {
        	do {
        		System.out.print("Enter grade for subject " + (i+1) + ": ");
        		grades[i] = input.nextDouble();
        		totGrades = totGrades + grades[i];
        		i++;
        	}
        	while( i < numSubjects);
        	}
        else {
        	System.out.print("Enter grade for subject " + (i+1) + ": ");
        	grades[i] = input.nextInt();
        	totGrades = grades[i];
        	i++;
        }
        isComputed = false;
        System.out.println("===== STUDENT SAVED ===== ");
        return;
	}
	
	//*Compute Student Average
	public static void ComputeAve() {
		if (isComputed == true){
			System.out.println("Average: " + average);
			status = (average >= 75) ? "PASS" : "FAIL";
			System.out.println("Status: " + status);			
			return;
		}
		else {
			average = 0;
			if (studentName == null) {
				System.out.println("===== Invalid option. Add Student Information first ===== ");
			}
			else {
				average = totGrades / numSubjects;
				System.out.println("Average: " + average);
				status = (average >= 75) ? "PASS" : "FAIL";
				System.out.println("Status: " + status);			
				isComputed = true;
			}
			return;
		}
	}
	
	//* Display Student Information
	public static void DisplayInfo() {
		if (studentName == null) {
			System.out.println("===== Invalid option. Add Student Information first ===== ");
		}
		else if(studentName != null && average == 0 ){
			System.out.println("===== Invalid option. Compute Student Average first ===== ");
		}
		else {
			System.out.println("Student Name: " + studentName);
			System.out.println("Student ID: " + studentID);
			System.out.println("Average Grade: " + average);
			System.out.println("Status: " + status);			
		}
		return;
	}
}
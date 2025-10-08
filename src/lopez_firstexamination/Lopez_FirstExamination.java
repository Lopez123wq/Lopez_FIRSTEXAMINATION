
package lopez_firstexamination;

import java.util.Scanner;
public class Lopez_FirstExamination {

    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Ask how many students to enroll
        System.out.print("Enter number of students to enroll: ");
        int numStudents = scanner.nextInt();
        scanner.nextLine(); // consume newline
        
        // Create arrays to store student information
        String[] fullNames = new String[numStudents];
        String[] addresses = new String[numStudents];
        int[] gradeLevels = new int[numStudents];
        String[] genders = new String[numStudents];
        double[] gwas = new double[numStudents];
        String[] remarks = new String[numStudents];
        
        // Enroll students
        for (int i = 0; i < numStudents; i++) {
            System.out.println("\n--- Enrolling Student " + (i + 1) + " ---");
            
            System.out.print("Enter Full Name: ");
            fullNames[i] = scanner.nextLine();
            
            System.out.print("Enter Address: ");
            addresses[i] = scanner.nextLine();
            
            System.out.print("Enter Grade Level: ");
            gradeLevels[i] = scanner.nextInt();
            scanner.nextLine(); // consume newline
            
            System.out.print("Enter Gender: ");
            genders[i] = scanner.nextLine();
            
            System.out.print("Enter GWA (General Weighted Average): ");
            gwas[i] = scanner.nextDouble();
            scanner.nextLine(); // consume newline
            
            // Automatically determine if PASSED or FAILED
            if (gwas[i] >= 75) {
                remarks[i] = "PASSED";
            } else {
                remarks[i] = "FAILED";
            }
        }
        
        // Display all enrolled students
        System.out.println("\n========================================");
        System.out.println("       ENROLLED STUDENTS REPORT");
        System.out.println("========================================");
        
        for (int i = 0; i < numStudents; i++) {
            System.out.println("\nStudent " + (i + 1) + ":");
            System.out.println("Full Name: " + fullNames[i]);
            System.out.println("Address: " + addresses[i]);
            System.out.println("Grade Level: " + gradeLevels[i]);
            System.out.println("Gender: " + genders[i]);
            System.out.println("GWA: " + gwas[i] + "%");
            System.out.println("Remarks: " + remarks[i]);
            System.out.println("----------------------------------------");
        }
        
        scanner.close();
    }
}
    
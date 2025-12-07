// Java Basic Structure
// Primitive Data Types
// Input–Output (Scanner + Print)
// Debugging THSE ARE THE BASCI TOPICS


import java.util.Scanner;
class Main {             // This is class name of java
    public static void main(String[] args) {      // This is main method of java
    Scanner sc = new Scanner(System.in);             // Create Scanner object for input
 
        
        // Input: name
        System.out.print("Enter your name: ");   // this both are input 
        String name = sc.nextLine();
        
        // Input: age
        System.out.print("Enter your age: ");
        int age = sc.nextInt();
        
        // Input: marks
        System.out.print("Enter your marks: ");
        float marks = sc.nextFloat();
        
        // Input: passed or not
        System.out.print("Did you pass? (true/false): ");
        boolean passed = sc.nextBoolean();
        
        // Output: print all values
        System.out.println("\n===== Student Info =====");  // this is shows output
        System.out.println("Name: " + name); 
        System.out.println("Age: " + age);
        System.out.println("Marks: " + marks);
        System.out.println("Passed: " + passed);
        
        // Example of char                             // this is the primitve data  types
        char grade = 'A';
        System.out.println("Grade: " + grade);
    }
}

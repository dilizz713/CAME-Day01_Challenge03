package lk.ijse.gdse71;

import lk.ijse.gdse71.model.Student;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Student> studentList = new ArrayList<>();

        while (true) {
            System.out.print("Enter Student ID (or type 'exit' to finish): ");
            String studentId = scanner.nextLine();
            if (studentId.equals("exit")) {
                break;
            }

            if(studentId.isEmpty()){
                System.out.println("Student ID cannot be empty. Please try again.");
                continue;
            }

            System.out.print("Enter Student Name: ");
            String name = scanner.nextLine();

            if(name.isEmpty()){
                System.out.println("Student Name cannot be empty. Please try again.");
                continue;
            }

            Student student = new Student(studentId , name);
            studentList.add(student);
            System.out.println("Added: " +  studentId + " - " +  name);
        }

        scanner.close();
    }
}
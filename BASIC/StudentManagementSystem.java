import java.util.ArrayList;
import java.util.Scanner;

class Student {

    int id;
    String name;
    String fatherName;
    String motherName;
    String branch;
    String college;
    int semester;
    String favLanguage;

    Student(int id, String name, String fatherName, String motherName,
            String branch, String college, int semester, String favLanguage) {

        this.id = id;
        this.name = name;
        this.fatherName = fatherName;
        this.motherName = motherName;
        this.branch = branch;
        this.college = college;
        this.semester = semester;
        this.favLanguage = favLanguage;
    }
}

public class StudentManagementSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        int choice;

        do {

            System.out.println("\n\t\t--- Student Management System ---");
            System.out.println("\t\t1. Add Student");
            System.out.println("\t\t2. View Students");
            System.out.println("\t\t3. Update Student");
            System.out.println("\t\t4. Delete Student");
            System.out.println("\t\t5. Exit");

            System.out.print("\n\t\tEnter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                // ADD STUDENT
                case 1:

                    System.out.print("\n\t\tEnter Student ID: ");
                    int id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("\t\tEnter Student Name: ");
                    String name = sc.nextLine();

                    System.out.print("\t\tEnter Father Name: ");
                    String fatherName = sc.nextLine();

                    System.out.print("\t\tEnter Mother Name: ");
                    String motherName = sc.nextLine();

                    System.out.print("\t\tEnter Branch: ");
                    String branch = sc.nextLine();

                    System.out.print("\t\tEnter College Name: ");
                    String college = sc.nextLine();

                    System.out.print("\t\tEnter Semester: ");
                    int semester = sc.nextInt();

                    sc.nextLine();

                    System.out.print("\t\tEnter Favourite Programming Language: ");
                    String favLanguage = sc.nextLine();

                    students.add(new Student(id, name, fatherName, motherName,
                            branch, college, semester, favLanguage));

                    System.out.println("\n\t\tStudent Added Successfully!");
                    break;

                // VIEW STUDENTS
                case 2:

                    if (students.isEmpty()) {

                        System.out.println("\n\t\tNo Students Found!");

                    } else {

                        System.out.println("\n\t\t--- Student Records ---");

                        for (Student s : students) {

                            System.out.println("\t\tID            : " + s.id);
                            System.out.println("\t\tName          : " + s.name);
                            System.out.println("\t\tFather Name   : " + s.fatherName);
                            System.out.println("\t\tMother Name   : " + s.motherName);
                            System.out.println("\t\tBranch        : " + s.branch);
                            System.out.println("\t\tCollege       : " + s.college);
                            System.out.println("\t\tSemester      : " + s.semester);
                            System.out.println("\t\tFav Language  : " + s.favLanguage);
                            System.out.println("\t\t------------------------------");
                        }
                    }

                    break;

                // UPDATE STUDENT
                case 3:

                    System.out.print("\n\t\tEnter Student ID to Update: ");
                    int updateId = sc.nextInt();

                    boolean foundUpdate = false;

                    for (Student s : students) {

                        if (s.id == updateId) {

                            sc.nextLine();

                            System.out.print("\t\tEnter New Name: ");
                            s.name = sc.nextLine();

                            System.out.print("\t\tEnter New Father Name: ");
                            s.fatherName = sc.nextLine();

                            System.out.print("\t\tEnter New Mother Name: ");
                            s.motherName = sc.nextLine();

                            System.out.print("\t\tEnter New Branch: ");
                            s.branch = sc.nextLine();

                            System.out.print("\t\tEnter New College: ");
                            s.college = sc.nextLine();

                            System.out.print("\t\tEnter New Semester: ");
                            s.semester = sc.nextInt();

                            sc.nextLine();

                            System.out.print("\t\tEnter New Favourite Language: ");
                            s.favLanguage = sc.nextLine();

                            System.out.println("\n\t\tStudent Updated Successfully!");

                            foundUpdate = true;
                            break;
                        }
                    }

                    if (!foundUpdate) {
                        System.out.println("\n\t\tStudent ID Not Found!");
                    }

                    break;

                // DELETE STUDENT
                case 4:

                    System.out.print("\n\t\tEnter Student ID to Delete: ");
                    int deleteId = sc.nextInt();

                    boolean foundDelete = false;

                    for (Student s : students) {

                        if (s.id == deleteId) {

                            students.remove(s);

                            System.out.println("\n\t\tStudent Deleted Successfully!");

                            foundDelete = true;
                            break;
                        }
                    }

                    if (!foundDelete) {
                        System.out.println("\n\t\tStudent ID Not Found!");
                    }

                    break;

                // EXIT
                case 5:

                    System.out.println("\n\t\tExiting Program...");
                    break;

                default:

                    System.out.println("\n\t\tInvalid Choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}
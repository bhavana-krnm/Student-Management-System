import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Collections;
import java.util.Scanner;

public class StudentManagementSystem{
    static ArrayList<String> names=new ArrayList<>();
    static ArrayList<Integer> marks=new ArrayList<>();
    static LinkedList<String> attendance=new LinkedList<>();
    static Scanner sc=new Scanner(System.in);
    static void addStudent(){
        System.out.print("Enter Student Name: ");
        String name=sc.next();
        System.out.print("Enter Student Marks: ");
        int mark=sc.nextInt();
        if(mark<0||mark>100){
            System.out.println("Invalid Marks!");
            return;
        }
        names.add(name);
        marks.add(mark);
        System.out.println("Student Added Successfully!");
    }
    static void displayStudents(){
        if(names.isEmpty()){
            System.out.println("No Students Found!");
            return;
        }
        System.out.println("--------- STUDENT RECORDS ---------");
        System.out.println("Student Name    Marks");
        for(int i=0;i<names.size();i++){
            System.out.println(names.get(i)+"    "+marks.get(i));
        }
        System.out.println("Total Students: "+names.size());
    }
    static void searchStudent(){
        System.out.print("Enter Student Name: ");
        String name=sc.next();
        int index=names.indexOf(name);
        if(index!=-1){
            System.out.println("Student Found!");
            System.out.println("Name: "+names.get(index));
            System.out.println("Marks: "+marks.get(index));
        }
        else{
            System.out.println("Student Not Found!");
        }
    }
    static void updateStudent(){
        System.out.print("Enter Student Name: ");
        String name=sc.next();
        int index=names.indexOf(name);
        if(index!=-1){
            System.out.print("Enter New Marks: ");
            int mark=sc.nextInt();
            if(mark<0||mark>100){
                System.out.println("Invalid Marks!");
                return;
            }
            marks.set(index,mark);
            System.out.println("Student Marks Updated Successfully!");
        }
        else{
            System.out.println("Student Not Found!");
        }
    }
    static void removeStudent(){
        System.out.print("Enter Student Name: ");
        String name=sc.next();
        int index=names.indexOf(name);
        if(index!=-1){
            names.remove(index);
            marks.remove(index);
            attendance.remove(name);
            System.out.println("Student Removed Successfully!");
        }
        else{
            System.out.println("Student Not Found!");
        }
    }
    static void addAttendance(){
        System.out.print("Enter Student Name: ");
        String name=sc.next();
        if(!names.contains(name)){
            System.out.println("Student Not Found!");
            return;
        }
        System.out.print("Add at Beginning or End? (B/E): ");
        String choice=sc.next();
        if(choice.equalsIgnoreCase("B")){
            attendance.addFirst(name);
        }
        else{
            attendance.addLast(name);
        }
        System.out.println("Attendance Added Successfully!");
    }
    static void displayAttendance(){
        if(attendance.isEmpty()){
            System.out.println("No Students Present!");
            return;
        }
        System.out.println("--------- ATTENDANCE ---------");
        for(String name:attendance){
            System.out.println(name);
        }
        System.out.println("Total Present: "+attendance.size());
    }
    static void removeAttendance(){
        System.out.print("Enter Student Name: ");
        String name=sc.next();
        if(attendance.remove(name)){
            System.out.println("Attendance Removed Successfully!");
        }
        else{
            System.out.println("Student Not Found in Attendance!");
        }
    }
    static void statistics(){
        if(marks.isEmpty()){
            System.out.println("No Student Records Found!");
            return;
        }
        int highest=Collections.max(marks);
        int lowest=Collections.min(marks);
        int total=0;
        int above75=0;
        for(int mark:marks){
            total+=mark;
            if(mark>75){
                above75++;
            }
        }
        System.out.println("Total Students: "+names.size());
        System.out.println("Highest Marks: "+highest);
        System.out.println("Lowest Marks: "+lowest);
        System.out.printf("Average Marks: %.2f%n",(double)total/marks.size());
        System.out.println("Students Above 75: "+above75);
    }

    static void sortStudents(){
        ArrayList<String> sortedNames=new ArrayList<>(names);
        System.out.println("1. Alphabetical Order");
        System.out.println("2. Reverse Order");
        System.out.print("Enter Choice: ");
        int choice=sc.nextInt();
        if(choice==1){
            Collections.sort(sortedNames);
        }
        else if(choice==2){
            Collections.sort(sortedNames);
            Collections.reverse(sortedNames);
        }
        else{
            System.out.println("Invalid Choice!");
            return;
        }
        for(String name:sortedNames){
            System.out.println(name);
        }
    }

    public static void main(String[] args){
        int choice;
        System.out.println("=================================");
        System.out.println("      STUDENT MANAGEMENT SYSTEM");
        System.out.println("=================================");
        System.out.println("1. Add Student");
        System.out.println("2. Display All Students");
        System.out.println("3. Search Student");
        System.out.println("4. Update Student Marks");
        System.out.println("5. Remove Student");
        System.out.println("6. Add Student Attendance");
        System.out.println("7. Display Attendance");
        System.out.println("8. Remove Attendance");
        System.out.println("9. Display Student Statistics");
        System.out.println("10. Sort Student Names");
        System.out.println("11. Exit");
        System.out.print("Enter Your Choice: ");    
        choice=sc.nextInt();
        switch(choice){
            case 1:
                addStudent();
                break;
            case 2:
                displayStudents();
                break;
            case 3:
                searchStudent();
                break;
            case 4:
                updateStudent();
                break;
            case 5:
                removeStudent();
                break;
            case 6:
                addAttendance();
                break;
            case 7:
                displayAttendance();
                break;
            case 8:
                removeAttendance();
                break;
            case 9:
                statistics();
                break;
            case 10:
                sortStudents();
                break;
            case 11:
                break;
            default:
                System.out.println("Invalid Choice!");
        }         
    sc.close();
    }
}
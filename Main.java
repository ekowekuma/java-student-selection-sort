import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        ArrayList<Student> students = new ArrayList<>();

        students.add(new Student(105, "Evans", "Denver"));
        students.add(new Student(101, "Ama", "Chicago"));
        students.add(new Student(110, "Kojo", "Houston"));
        students.add(new Student(103, "Jude", "Madison"));
        students.add(new Student(108, "Cynthia", "Phoenix"));
        students.add(new Student(102, "Ivy", "Atlanta"));
        students.add(new Student(109, "Tasja", "Orlando"));
        students.add(new Student(104, "Kwame", "Dallas"));
        students.add(new Student(107, "Abena", "Seattle"));
        students.add(new Student(106, "Nana", "Boston"));

        System.out.println("Original List:");
        printStudents(students);

        SelectionSortUtil.selectionSort(students, new SortByName());
        System.out.println("\nSorted by Name:");
        printStudents(students);

        SelectionSortUtil.selectionSort(students, new SortByRollNo());
        System.out.println("\nSorted by Roll Number:");
        printStudents(students);
    }

    public static void printStudents(ArrayList<Student> students) {
        for (Student s : students) {
            System.out.println(s);
        }
    }
}
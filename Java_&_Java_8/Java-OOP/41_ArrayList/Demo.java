/*
 * Question 40 (41_ArrayList) — ArrayList of Student
 *
 * ArrayList<Student> বানাও, কয়েকটা Student add করো, একটা remove করো,
 * তারপর iterate করে বাকিদের দেখাও ও মোট সংখ্যা print করো।
 *
 * Output:
 * Total Students: 3
 */

import java.util.ArrayList;

public class Demo {
    public static void main(String[] args) {
        System.out.println("Suuuuuuuuu!!!");
    
        ArrayList<Student> students = new ArrayList<>();
        students.add(new Student("Supriya", 10));
        students.add(new Student("roni", 3));
        students.add(1, new Student("rupak", 40));
        System.out.println(students.get(0));

        students.forEach(student-> System.out.println(student.name));

    }
}

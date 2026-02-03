package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
       Student[] students = new Student[5];
       students[0] = new Student("Daniel ", 20);
       students[1] = new Student("Sanzhar ", 20 );
       students[2] = new Student("Altynay ", 19);
       students[3] = new Student("Baiel ", 19);
       students[4] = new Student("Alma ", 33);

        for (int i = 0; i < students.length; i++) {
            System.out.println(students[i]);
        }
    }
}

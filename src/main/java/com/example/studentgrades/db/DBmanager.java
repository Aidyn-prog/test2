package com.example.studentgrades.db;

import com.example.studentgrades.ListStudent.Student;
import lombok.Getter;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;

public class DBmanager {
    private static int id = 9;

    @Getter
    public static ArrayList<Student> list = new ArrayList<>();

    static {
        list.add(new Student(1,"Name","Surname",88,"B"));
        list.add(new Student(2,"Name","Surname",91,"A"));
        list.add(new Student(3,"Name","Surname",65,"C"));
        list.add(new Student(4,"Name","Surname",48,"F"));
        list.add(new Student(5,"Name","Surname",100,"A"));
        list.add(new Student(6,"Name","Surname",33,"F"));
        list.add(new Student(7,"Name","Surname",77,"B"));
        list.add(new Student(8,"Name","Surname",51,"D"));
    }

    public static void addStudent(Student student) {

        student.setId(id);
        id++;
        if (student.getExam()>90){
            student.setMark("A");
        }
        else if (student.getExam()<89 && student.getExam()>75) {
           student.setMark("B");
        }
        else if (student.getExam()<74 && student.getExam()>60) {
            student.setMark("С");
        }
        else if (student.getExam()<59 && student.getExam()>50) {
            student.setMark("D");
        }
        else {
            student.setMark("F");
        }

        list.add(student);
    }
}

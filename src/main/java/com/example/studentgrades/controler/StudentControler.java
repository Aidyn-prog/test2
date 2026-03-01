package com.example.studentgrades.controler;

import com.example.studentgrades.ListStudent.Student;
import com.example.studentgrades.db.DBmanager;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class StudentControler {

    @GetMapping(value = "/")
    public String getPageList(Model model){
        model.addAttribute("students", DBmanager.getList());
        return "main";
    }

    @GetMapping(value = "/add-student")
    public String pageAddStudent(){

        return "addStudent";
    }

    @PostMapping(value = "/add-studentInList")
    public String addStudent(Student student){
        DBmanager.addStudent(student);
        return "redirect:/";
    }



}

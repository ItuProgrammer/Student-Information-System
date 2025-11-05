// package com.example.studentinfosystem.model;
// import java.util.*;

// public class Student {
//     private String name, email, phone;
//     private List<Course> courses = new ArrayList<>();
//     private List<Grade> grades = new ArrayList<>();

//     public Student(String name, String email, String phone){
//         this.name = name; this.email = email; this.phone = phone;
//     }

//     public void addCourse(String name, String code){
//         courses.add(new Course(name, code));
//     }

//     public void addGrade(String course, String value){
//         grades.add(new Grade(course, value));
//     }

//     public List<Course> getCourses(){ return courses; }
//     public List<Grade> getGrades(){ return grades; }

//     // Getters & Setters
//     public String getName(){ return name; }
//     public void setName(String name){ this.name = name; }
//     public String getEmail(){ return email; }
//     public void setEmail(String email){ this.email = email; }
//     public String getPhone(){ return phone; }
//     public void setPhone(String phone){ this.phone = phone; }

//     public static class Course {
//         public String name, code;
//         public Course(String n, String c){ this.name = n; this.code = c; }
//         public String getName(){ return name; }
//         public String getCode(){ return code; }
//     }

//     public static class Grade {
//         public String course, value;
//         public Grade(String c, String v){ this.course = c; this.value = v; }
//         public String getCourse(){ return course; }
//         public String getValue(){ return value; }
//     }
// }






package com.example.studentinfosystem.model;

public class Student {
    private String name;
    private String email;
    private String password;
    private String program;
    private String year;

    public Student() {}

    public Student(String name, String email, String password, String program, String year) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.program = program;
        this.year = year;
    }

    // Getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getProgram() { return program; }
    public void setProgram(String program) { this.program = program; }

    public String getYear() { return year; }
    public void setYear(String year) { this.year = year; }
}

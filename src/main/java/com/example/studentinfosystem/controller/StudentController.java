package com.example.studentinfosystem.controller;

import com.example.studentinfosystem.model.Student;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@Controller
public class StudentController {

    // Simulated "database"
    private static Map<String, Student> students = new HashMap<>();

    // Home redirect
    @GetMapping("/")
    public String home() {
        return "redirect:/login";
    }

    // 🧾 Registration form
    @GetMapping("/register")
    public String showRegistrationForm(Model model) {
        model.addAttribute("student", new Student());
        return "register";
    }

    // Handle registration form submission
    @PostMapping("/register")
    public String registerStudent(@ModelAttribute Student student, Model model) {
        if (students.containsKey(student.getEmail())) {
            model.addAttribute("error", "Email already registered. Please login instead.");
            return "register";
        }
        students.put(student.getEmail(), student);
        model.addAttribute("message", "Registration successful! Please login.");
        return "login";
    }

    // 🔐 Login form
    @GetMapping("/login")
    public String showLoginForm() {
        return "login";
    }

    // Handle login logic
    @PostMapping("/login")
    public String processLogin(@RequestParam String email,
                               @RequestParam String password,
                               Model model,
                               HttpSession session) {
        Student student = students.get(email);

        if (student == null || !student.getPassword().equals(password)) {
            model.addAttribute("error", "Invalid email or password.");
            return "login";
        }

        // Store student in session
        session.setAttribute("loggedInStudent", student);
        return "redirect:/dashboard";
    }

    // 🎓 Dashboard (protected)
    @GetMapping("/dashboard")
    public String showDashboard(Model model, HttpSession session) {
        Student student = (Student) session.getAttribute("loggedInStudent");
        if (student == null) {
            return "redirect:/login";
        }

        model.addAttribute("studentName", student.getName());
        model.addAttribute("email", student.getEmail());
        model.addAttribute("program", student.getProgram());
        model.addAttribute("year", student.getYear());
        return "dashboard";
    }

    // 🚪 Logout
    @GetMapping("/logout")
    public String logout(HttpSession session, Model model) {
        session.invalidate();
        model.addAttribute("message", "You have been logged out successfully.");
        return "login";
    }
    @GetMapping("/profile")
public String showProfile(Model model, HttpSession session) {
    // get logged-in student from session
    Student student = (Student) session.getAttribute("loggedInStudent");

    // if no one is logged in, go back to login page
    if (student == null) {
        return "redirect:/login";
    }

    // send student info to the profile page
    model.addAttribute("student", student);

    // open profile.html
    return "profile";
}
    @GetMapping("/grades")
    public String showGrades(Model model, HttpSession session) {
        // get logged-in student from session
        Student student = (Student) session.getAttribute("loggedInStudent");

        // if no one is logged in, go back to login page
        if (student == null) {
            return "redirect:/login";
        }

        // for demo, we use static grades
        Map<String, String> grades = new HashMap<>();
        grades.put("Math 101", "A");
        grades.put("History 201", "B+");
        grades.put("Science 301", "A-");

        // send grades to the grades page
        model.addAttribute("grades", grades);

        // open grades.html
        return "grades";
    }
}

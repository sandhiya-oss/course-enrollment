package com.example;

import java.util.*;

public class EnrollmentService {

    public Map<String, Set<String>> studentCourses = new HashMap<>();
    public Map<String, List<String>> coursePrerequisites = new HashMap<>();

    public String enroll(String studentId, String courseId) {

        studentCourses.putIfAbsent(studentId, new HashSet<>());

        if (studentCourses.get(studentId).contains(courseId)) {
            return "Already Enrolled!";
        }

        List<String> prereqs = coursePrerequisites.getOrDefault(courseId, new ArrayList<>());

        if (!studentCourses.get(studentId).containsAll(prereqs)) {
            return "Prerequisites not completed!";
        }

        studentCourses.get(studentId).add(courseId);
        return "Enrollment Successful!";
    }
}
package com.example;

import org.junit.Test;
import static org.junit.Assert.*;
import java.util.Arrays;

public class AppTest {

    @Test
    public void testDuplicateEnrollment() {
        EnrollmentService service = new EnrollmentService();

        service.enroll("S1", "C1");
        String result = service.enroll("S1", "C1");

        assertEquals("Already Enrolled!", result);
    }

    @Test
    public void testPrerequisiteValidation() {
        EnrollmentService service = new EnrollmentService();

        service.coursePrerequisites.put("C2", Arrays.asList("C1"));

        String result = service.enroll("S1", "C2");

        assertEquals("Prerequisites not completed!", result);
    }
}
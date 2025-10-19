package com.example.cv;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class MyCvTest {

    private MyCv myCv;

    @BeforeClass
    public void buildCv() {
        myCv = MyCv.builder()
                .name("Nayana Hegde")
                .age(22)
                .address("Honnavar, Karnataka, India")
                .email("nayanahegde@gmail.com")
                .education("B.E. in Information Science, Canara Engineering College")
                .skills("Java, Python, Selenium, React, Node.js, MongoDB, Manual Testing")
                .experience("Intern at XYZ")
                .build();
    }

    @Test
    public void printCv() {
        System.out.println("============== MY CV ==============");
        System.out.println(myCv);
        System.out.println("===================================");
    }

    @AfterClass
    public void validateCvFields() {
        assertThat(myCv.getName()).isNotEmpty();
        assertThat(myCv.getEmail()).contains("@");
        assertThat(myCv.getEducation()).isNotBlank();
        assertThat(myCv.getSkills()).isNotBlank();
        assertThat(myCv.getExperience()).isNotBlank();
        System.out.println("All CV fields validated successfully!");
    }
}

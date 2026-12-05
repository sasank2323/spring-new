package com.example.demo.Controller;

import com.example.demo.Entity.Student;
import com.example.demo.Repository.StudentRepository;
import com.example.demo.TestContainerConfiguration;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.annotation.Before;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webtestclient.autoconfigure.AutoConfigureWebTestClient;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.reactive.server.WebTestClient;
import org.testcontainers.utility.TestcontainersConfiguration;

import static org.junit.jupiter.api.Assertions.*;

@AutoConfigureWebTestClient(timeout = "100000")
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@Import(TestContainerConfiguration.class)
@RequiredArgsConstructor
class StudentTestIT {
    private Student student;
    @Autowired
    private WebTestClient webTestClient;
    @Autowired
    private StudentRepository studentRepository;

    @BeforeEach
    void setup()
    {
        student=Student.builder().name("John Doe")
                .email("john.doe@example.com").age(20)
                .department("Computer Science")
                .build();
    }

    @Test
    public void saveemployee() {
       Student s= studentRepository.save(student);
       webTestClient.get().uri("/api/v1/student/{id}", s.getId())
               .exchange()
               .expectStatus().isOk()
               .expectBody(Student.class)
               .value(responseStudent -> {
                   assertEquals(s.getId(), responseStudent.getId());
                   assertEquals(s.getName(), responseStudent.getName());
                   assertEquals(s.getEmail(), responseStudent.getEmail());
                   assertEquals(s.getAge(), responseStudent.getAge());
                   assertEquals(s.getDepartment(), responseStudent.getDepartment());
               });
    }


    @Test
    void getemp() {
    }

    @Test
    void createemp() {

    }

    @Test
    void deleteemp() {
    }

    @Test
    void updateemp() {
    }

    @Test
    void getAllEmployees() {
    }

    @Test
    void getAllEmployeesByName() {
    }
}
package com.xSchool.Pro.xSchool.Pro.config;

import com.xSchool.Pro.xSchool.Pro.domain.entity.Student;
import com.xSchool.Pro.xSchool.Pro.domain.entity.Teacher;
import com.xSchool.Pro.xSchool.Pro.service.StudentService;
import com.xSchool.Pro.xSchool.Pro.service.TeacherService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataSeeder {

	// @Bean
	// CommandLineRunner seed(StudentService studentService, TeacherService teacherService) {
	// 	return args -> {
	// 		if (studentService.findAll().isEmpty()) {
	// 			Student s1 = new Student();
	// 			s1.setFirstName("Alice");
	// 			s1.setLastName("Johnson");
	// 			s1.setEmail("alice@example.com");
	// 			studentService.save(s1);

	// 			Student s2 = new Student();
	// 			s2.setFirstName("Bob");
	// 			s2.setLastName("Smith");
	// 			s2.setEmail("bob@example.com");
	// 			studentService.save(s2);
	// 		}

	// 		if (teacherService.findAll().isEmpty()) {
	// 			Teacher t1 = new Teacher();
	// 			t1.setFirstName("Grace");
	// 			t1.setLastName("Hopper");
	// 			t1.setEmail("grace@example.com");
	// 			teacherService.save(t1);
	// 		}
	// 	};
	// }
}



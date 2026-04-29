package tn.enis.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import tn.enis.dto.StudentDto;

@Service
public class StudentService {

	private List<StudentDto> students;

	public StudentService() {
		this.students = new ArrayList<>(List.of(new StudentDto(1, "Imen"), new StudentDto(2, "Emna")));
	}

	public void save(StudentDto studentDto) {
		students.add(studentDto);
	}

}

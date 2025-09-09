package in.SpringBoot.serviceimpementation;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.SpringBoot.enitiy.Student;
import in.SpringBoot.repository.StudentRepository;
import in.SpringBoot.service.StudentService;
@Service
public class Serviceimpl implements StudentService {
	
	@Autowired
	StudentRepository studentRepoitory;

	@Override
	public List<Student> getAllStudents(){
		
		List<Student> list=studentRepoitory.findAll();
		return list;
	}

	@Override
	public Student saveStudent(Student student) {
		// TODO Auto-generated method stub
		return studentRepoitory.save(student);
	}

	@Override
	public Student getById(int id ) {
		// TODO Auto-generated method stub
		return studentRepoitory.findById(id).get() ;
	}

	@Override
	public void deleteById(int id) {
		// TODO Auto-generated method stub
		studentRepoitory.deleteById(id);
		
	}
	
	
}


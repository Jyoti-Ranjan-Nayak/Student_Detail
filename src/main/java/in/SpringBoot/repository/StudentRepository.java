package in.SpringBoot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.SpringBoot.enitiy.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {

}

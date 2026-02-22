package hrms.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import hrms.entity.SystemEmployee;

public interface SystemEmployeeDao extends JpaRepository<SystemEmployee, Integer> {

}

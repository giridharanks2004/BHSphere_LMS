package com.bhsphere.lmsportal.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.bhsphere.lmsportal.Model.Module;
@Repository
public interface ModuleRepository extends JpaRepository<Module,Long> {
    List<Module> findByCourseId(Long id);
}

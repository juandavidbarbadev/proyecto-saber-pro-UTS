package com.uts.saberpro.repository;
import com.uts.saberpro.entity.Director;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface DirectorRepository extends JpaRepository<Director, Long> {
    List<Director> findByFacultadId(Long facultadId);
}

package in.scalive.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

import in.scalive.model.Dept;

public interface DpetRepository extends JpaRepository<Dept,Integer> {

}

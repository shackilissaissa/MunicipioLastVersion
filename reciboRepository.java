package teste1.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import teste1.demo.model.recibo;

@Repository
public interface reciboRepository extends JpaRepository<recibo, Long> {
}

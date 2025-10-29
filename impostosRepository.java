package teste1.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import teste1.demo.model.impostos;
import java.util.List;

@Repository
public interface impostosRepository extends JpaRepository<impostos, Long> {

    List<impostos> findByTipoImpostoIgnoreCase(String tipoImposto);

    List<impostos> findByTipoImpostoIgnoreCaseAndEstadoIgnoreCase(String tipoImposto, String estado);
}

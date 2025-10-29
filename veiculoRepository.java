package teste1.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import teste1.demo.model.veiculo;
import java.util.List;

public interface veiculoRepository extends JpaRepository<veiculo, Long> {
    veiculo findByMatricula(String matricula);

    List<veiculo> findByMatriculaContainingIgnoreCaseAndLivreteContainingIgnoreCaseAndTipoContainingIgnoreCase(
            String matricula, String livrete, String tipo
    );
}

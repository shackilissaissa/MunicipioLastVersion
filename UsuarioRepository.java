package teste1.demo.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import teste1.demo.model.usuario;

public interface UsuarioRepository extends JpaRepository<usuario, Long> {
    boolean existsByNome(String nome);
    boolean existsByNuit(String nuit);

    usuario findByNome(String nome);
}


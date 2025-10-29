package teste1.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import teste1.demo.model.usuario;
import teste1.demo.repository.UsuarioRepository;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
public class usuarioController {

    @Autowired
    private UsuarioRepository repo;

    // CREATE
    @PostMapping("/salvar")
    public String salvarUsuario(@RequestBody usuario user) {
        if (repo.existsByNome(user.getNome()) || repo.existsByNuit(user.getNuit())) {
            return "duplicado";
        }
        repo.save(user);
        return "sucesso";
    }

    // LOGIN
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody usuario user) {
        usuario existente = repo.findByNome(user.getNome());

        if (existente == null) {
            return ResponseEntity.status(404).body("nao_encontrado");
        }

        if (!existente.getSenha().equals(user.getSenha())) {
            return ResponseEntity.status(401).body("senha_invalida");
        }
        existente.setSenha(null);

        return ResponseEntity.ok(existente);
    }



    // READ
    @GetMapping("/listar")
    public List<usuario> listarUsuarios() {
        return repo.findAll();
    }

    // UPDATE
    @PutMapping("/atualizar/{id}")
    public String atualizarUsuario(@PathVariable Long id, @RequestBody usuario novoUser) {
        usuario existente = repo.findById(id).orElse(null);

        if (existente == null) {
            return "nao_encontrado";
        }

        existente.setNome(novoUser.getNome());
        existente.setEmail(novoUser.getEmail());
        existente.setTelefone(novoUser.getTelefone());
        existente.setBairro(novoUser.getBairro());
        existente.setSenha(novoUser.getSenha());
        existente.setNuit(novoUser.getNuit());
        existente.setBi(novoUser.getBi());

        repo.save(existente);
        return "sucesso";
    }
    @GetMapping("/{id}")
    public usuario getUsuario(@PathVariable Long id) {
        return repo.findById(id).orElse(null);
    }

    // DELETE
    @DeleteMapping("/apagar/{id}")
    public String apagarUsuario(@PathVariable Long id) {
        if (!repo.existsById(id)) {
            return "nao_encontrado";
        }
        repo.deleteById(id);
        return "sucesso";
    }
}

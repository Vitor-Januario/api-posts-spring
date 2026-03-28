package exercicio.controller;

import exercicio.model.Post;
import exercicio.service.PostService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class PostController {

    @Autowired
    private PostService service;

    @GetMapping("/posts")
    public List<Post> listar() {
        return service.findAll();
    }

    @GetMapping("/posts/{id}")
    public ResponseEntity<Post> buscar(@PathVariable Long id) {
        Post post = service.findById(id);

        if (post != null)
            return ResponseEntity.ok(post);

        return ResponseEntity.notFound().build();
    }

    @PostMapping("/posts")
    public ResponseEntity<Post> criar(@RequestBody Post post) {
        return ResponseEntity.ok(service.add(post));
    }

    @PutMapping("/posts/{id}")
    public ResponseEntity<Post> atualizar(@PathVariable Long id, @RequestBody Post post) {
        Post atualizado = service.update(id, post);

        if (atualizado != null)
            return ResponseEntity.ok(atualizado);

        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/posts/{id}")
    public ResponseEntity<String> deletar(@PathVariable Long id) {
        if (service.delete(id))
            return ResponseEntity.ok("Post removido");

        return ResponseEntity.status(404).body("Post não encontrado");
    }
}
package com.example.demo.controllers;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Comment;
import com.example.demo.model.Producto;
import com.example.demo.repo.comentarioRepo;
import com.example.demo.repo.productoRepo;

@RestController
public class ComentarioController {

@Autowired
comentarioRepo repo;
@Autowired
productoRepo repoProducto;
@GetMapping("comentarios")
  public List<Comment> findAllcomentarios() {
    return this.repo.findAll();
  }

@PostMapping("comentario")
  public Comment addcomentario(@RequestBody Comment comentario) {

    return repo.save(comentario);
  }
@PostMapping("comentario/{productId}")
public ResponseEntity<Comment> addcomentario(@RequestBody Comment comentario, @PathVariable String productId) {
  Optional<Producto> p = repoProducto.findById(productId);
  if (p.isEmpty()) {
    return ResponseEntity.notFound().build();
  }
  comentario.setProducto(p.get());
  return ResponseEntity.ok(repo.save(comentario));
}
@GetMapping("comentarios/{productId}")
public ResponseEntity<Set<Comment>> getCommentsByProduct(@PathVariable String productId) {
  return repoProducto.findById(productId)
      .map(p -> ResponseEntity.ok(p.getComentarios()))
      .orElseGet(() -> ResponseEntity.notFound().build());
}

@GetMapping("comentario/{id}")
public ResponseEntity<Comment> getById(@PathVariable String id) {
  return repo.findById(id)
      .map(ResponseEntity::ok)
      .orElseGet(() -> ResponseEntity.notFound().build());
}

@PutMapping("comentario/{id}")
public Comment putusuari(@PathVariable String id, @RequestBody Comment comentario) {
    comentario.setId(id);
    return repo.save(comentario);
}

@DeleteMapping("comentario/{id}")
public String deleteMailbox(@PathVariable String id) {
    repo.deleteById(id);
    return "{\"success\":true}";
}
}


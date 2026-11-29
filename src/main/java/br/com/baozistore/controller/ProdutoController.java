package br.com.baozistore.controller;
import br.com.baozistore.model.*;
import br.com.baozistore.repository.*;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.dao.DataIntegrityViolationException;
import java.util.List;
import java.net.URI;
import static java.util.Objects.requireNonNull;
@RestController
@RequestMapping("/api/produtos")
public class ProdutoController {
 private final ProdutoRepository repo;
 private final PedidoRepository pedidos;
 public ProdutoController(ProdutoRepository repo, PedidoRepository pedidos) { this.repo=repo; this.pedidos=pedidos; }
 @PostMapping
 public ResponseEntity<Produto> criar(@Valid @RequestBody Produto dados) {

  Produto salvo=repo.save(requireNonNull(dados));
  return ResponseEntity.created(requireNonNull(URI.create("/api/produtos/"+salvo.getId()))).body(salvo);
 }
 @GetMapping public List<Produto> listar() { return repo.findAll(); }
 @GetMapping("/{id}") public Produto buscar(@PathVariable Long id) {
  return repo.findById(requireNonNull(id)).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Registro não encontrado"));
 }
 @PutMapping("/{id}") public Produto atualizar(@PathVariable Long id, @Valid @RequestBody Produto dados) {
  Produto atual=buscar(id);

  atual.setNome(dados.getNome());
  atual.setPreco(dados.getPreco());
  atual.setEstoque(dados.getEstoque());
  return repo.save(atual);
 }
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
 public void excluir(@PathVariable Long id) {
  Produto atual=buscar(id);
  if (pedidos.existsByProdutoId(id)) throw new ResponseStatusException(HttpStatus.CONFLICT, "Registro possui pedidos vinculados");
  try { repo.delete(requireNonNull(atual)); repo.flush(); } catch (DataIntegrityViolationException e) { throw new ResponseStatusException(HttpStatus.CONFLICT,"Registro possui vínculos"); }
 }

}

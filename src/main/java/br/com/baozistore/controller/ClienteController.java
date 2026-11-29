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
@RequestMapping("/api/clientes")
public class ClienteController {
 private final ClienteRepository repo;
 private final PedidoRepository pedidos;
 public ClienteController(ClienteRepository repo, PedidoRepository pedidos) { this.repo=repo; this.pedidos=pedidos; }
 @PostMapping
 public ResponseEntity<Cliente> criar(@Valid @RequestBody Cliente dados) {

  Cliente salvo=repo.save(requireNonNull(dados));
  return ResponseEntity.created(requireNonNull(URI.create("/api/clientes/"+salvo.getId()))).body(salvo);
 }
 @GetMapping public List<Cliente> listar() { return repo.findAll(); }
 @GetMapping("/{id}") public Cliente buscar(@PathVariable Long id) {
  return repo.findById(requireNonNull(id)).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Registro não encontrado"));
 }
 @PutMapping("/{id}") public Cliente atualizar(@PathVariable Long id, @Valid @RequestBody Cliente dados) {
  Cliente atual=buscar(id);

  atual.setNome(dados.getNome());
  atual.setClienteDesde(dados.getClienteDesde());
  return repo.save(atual);
 }
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
 public void excluir(@PathVariable Long id) {
  Cliente atual=buscar(id);
  if (pedidos.existsByClienteId(id)) throw new ResponseStatusException(HttpStatus.CONFLICT, "Registro possui pedidos vinculados");
  try { repo.delete(requireNonNull(atual)); repo.flush(); } catch (DataIntegrityViolationException e) { throw new ResponseStatusException(HttpStatus.CONFLICT,"Registro possui vínculos"); }
 }

}

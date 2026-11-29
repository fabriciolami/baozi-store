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
@RequestMapping("/api/pedidos")
public class PedidoController {
 private final PedidoRepository repo;
 private final ClienteRepository clientes;
 private final ProdutoRepository produtos;
 public PedidoController(PedidoRepository repo, ClienteRepository clientes, ProdutoRepository produtos) { this.repo=repo; this.clientes=clientes; this.produtos=produtos; }
 @PostMapping
 public ResponseEntity<Pedido> criar(@Valid @RequestBody Pedido dados) {
  validar(dados);
  Pedido salvo=repo.save(requireNonNull(dados));
  return ResponseEntity.created(requireNonNull(URI.create("/api/pedidos/"+salvo.getId()))).body(salvo);
 }
 @GetMapping public List<Pedido> listar() { return repo.findAll(); }
 @GetMapping("/{id}") public Pedido buscar(@PathVariable Long id) {
  return repo.findById(requireNonNull(id)).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Registro não encontrado"));
 }
 @PutMapping("/{id}") public Pedido atualizar(@PathVariable Long id, @Valid @RequestBody Pedido dados) {
  Pedido atual=buscar(id);
  validar(dados);
  atual.setClienteId(dados.getClienteId());
  atual.setProdutoId(dados.getProdutoId());
  atual.setQuantidade(dados.getQuantidade());
  return repo.save(atual);
 }
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
 public void excluir(@PathVariable Long id) {
  Pedido atual=buscar(id);

  try { repo.delete(requireNonNull(atual)); repo.flush(); } catch (DataIntegrityViolationException e) { throw new ResponseStatusException(HttpStatus.CONFLICT,"Registro possui vínculos"); }
 }
 private void validar(Pedido dados) {
  if (!clientes.existsById(requireNonNull(dados.getClienteId()))) throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Cliente não encontrado");
  Produto produto=produtos.findById(requireNonNull(dados.getProdutoId())).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Produto não encontrado"));
  if (!produto.getEstoque()) throw new ResponseStatusException(HttpStatus.CONFLICT,"Produto indisponível");
 }
}

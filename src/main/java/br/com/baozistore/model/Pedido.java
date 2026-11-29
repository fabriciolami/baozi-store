package br.com.baozistore.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
import java.math.BigDecimal;
import com.fasterxml.jackson.annotation.JsonIgnore;
@Entity
@Table(name="pedidos")
public class Pedido {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
 private Long id;
 @com.fasterxml.jackson.annotation.JsonProperty(access=com.fasterxml.jackson.annotation.JsonProperty.Access.READ_ONLY)
 public Long getId() { return id; }
 @NotNull @Positive
 @Column(name="cliente_id", nullable=false)
 private Long clienteId;
 public Long getClienteId() { return clienteId; }
 public void setClienteId(Long clienteId) { this.clienteId=clienteId; }
 @NotNull @Positive
 @Column(name="produto_id", nullable=false)
 private Long produtoId;
 public Long getProdutoId() { return produtoId; }
 public void setProdutoId(Long produtoId) { this.produtoId=produtoId; }
 @NotNull @Positive
 @Column(nullable=false)
 private Integer quantidade;
 public Integer getQuantidade() { return quantidade; }
 public void setQuantidade(Integer quantidade) { this.quantidade=quantidade; }
 @JsonIgnore @ManyToOne(fetch=FetchType.LAZY)
 @JoinColumn(name="cliente_id", insertable=false, updatable=false)
 private Cliente cliente;
 @JsonIgnore @ManyToOne(fetch=FetchType.LAZY)
 @JoinColumn(name="produto_id", insertable=false, updatable=false)
 private Produto produto;
}

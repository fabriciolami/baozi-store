package br.com.baozistore.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
import java.math.BigDecimal;
import com.fasterxml.jackson.annotation.JsonIgnore;
@Entity
@Table(name="produtos")
public class Produto {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
 private Long id;
 @com.fasterxml.jackson.annotation.JsonProperty(access=com.fasterxml.jackson.annotation.JsonProperty.Access.READ_ONLY)
 public Long getId() { return id; }
 @NotBlank @Size(max=150)
 @Column(nullable=false, length=150)
 private String nome;
 public String getNome() { return nome; }
 public void setNome(String nome) { this.nome=nome; }
 @NotNull @DecimalMin("0.01") @Digits(integer=10, fraction=2)
 @Column(nullable=false, precision=12, scale=2)
 private BigDecimal preco;
 public BigDecimal getPreco() { return preco; }
 public void setPreco(BigDecimal preco) { this.preco=preco; }
 @NotNull
 @Column(nullable=false)
 private Boolean estoque;
 public Boolean getEstoque() { return estoque; }
 public void setEstoque(Boolean estoque) { this.estoque=estoque; }
}

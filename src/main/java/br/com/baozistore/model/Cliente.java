package br.com.baozistore.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
import java.math.BigDecimal;
import com.fasterxml.jackson.annotation.JsonIgnore;
@Entity
@Table(name="clientes")
public class Cliente {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
 private Long id;
 @com.fasterxml.jackson.annotation.JsonProperty(access=com.fasterxml.jackson.annotation.JsonProperty.Access.READ_ONLY)
 public Long getId() { return id; }
 @NotBlank @Size(max=150)
 @Column(nullable=false, length=150)
 private String nome;
 public String getNome() { return nome; }
 public void setNome(String nome) { this.nome=nome; }
 @NotNull @PastOrPresent
 @Column(nullable=false)
 private LocalDate clienteDesde;
 public LocalDate getClienteDesde() { return clienteDesde; }
 public void setClienteDesde(LocalDate clienteDesde) { this.clienteDesde=clienteDesde; }
}

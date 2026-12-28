package com.ipartek.formacion.spring.iparflota.entidades;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

@Entity
@Table(name = "clientes")
public class Cliente {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@NotBlank
	@Pattern(regexp = "^([ABC]\\d{8})|([XYZ\\d]\\d{7}[A-Z])$")
	@Column(columnDefinition = "CHAR(9)")
	private String nif;
	
	@NotBlank
	@Size(max = 20)
	private String nombre;
	
	@NotBlank
	@Size(max = 40)
	private String apellidos;
	
	@NotBlank
	@Pattern(regexp = "^[A-Z]{2}[0-9]{2}[A-Z0-9]{4,30}$")
	@Size(max = 34)
	private String cuentaBancaria;
	
	@NotNull
	@OneToOne
	private Usuario usuario;

}

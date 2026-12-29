package com.ipartek.formacion.spring.iparflota.entidades;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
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
@Table(name = "vehiculos")
public class Vehiculo {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotBlank
	@Pattern(regexp = "^\\d{4}[A-Z]{3}$")
	@Size(max = 7)
	@Column(columnDefinition = "CHAR(7)", unique = true)
	private String matricula;

	@NotBlank
	@Size(max = 20)
	private String marca;

	@NotBlank
	@Size(max = 20)
	private String modelo;
	
	@NotBlank
	@Size(max = 20)
	private String tipo;

	@NotNull
	@Builder.Default
	private Estado estado = Estado.DISPONIBLE;

	public static enum Estado {
		DISPONIBLE, ALQUILADO, VENDIDO
	}
	
	@Min(0)
	private BigDecimal precioVenta;

}

package com.cibertec.app.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Column;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@Table(name="habitacion")
public class Habitacion {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="id_hab")
	private Long id;
	
	private String nombre;
	
	@Column(name="fecha_registro")
	private LocalDate fechaRegistro;
	
	@Column(name="precio_dia")
	private double precioDia;
	
	@Column(name="max_personas")
	private int maxPersonas;
	
	@Column(name="cantidad_noches")
	private int cantidadNoches;
	
	//inner join :v	
	@ManyToOne
	@JoinColumn(name="tipo_id")
	private TipoHabitacion tipoHabitacion;
	
	@Column(name = "imagen")
	private String imagen;

	
	
}

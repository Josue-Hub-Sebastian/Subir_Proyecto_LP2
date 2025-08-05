package com.cibertec.app.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@Table(name = "reserva")
public class Reserva {
	 	@Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	 	@Column(name="fecha_entrada")
	    private LocalDate fechaEntrada;
	 	
	 	@Column(name="fecha_salida")
	    private LocalDate fechaSalida;
	 	
	 	@Column(name="numero_personas")
	    private int numeroPersonas;
	 	
	 	private double total;
		
	 	
	 	//relacion con el usuario 
	 	@ManyToOne
	 	@JoinColumn(name="usuario_id")
	 	private Usuario usuario;
	 	
	 	//relacion con la habitacion 
	 	@ManyToOne
	 	@JoinColumn(name="habitacion_id")
	 	private Habitacion habitacion;
	   
		@OneToMany(mappedBy = "reserva", fetch = FetchType.LAZY)
	 	private List<ReservaServicio> listaReservaServicios;
}

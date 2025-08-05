package com.cibertec.app.entity;

import java.util.List;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "servicio")
public class Servicio {
	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    private String nombre;

	    @Column(columnDefinition = "TEXT")
	    private String descripcion;

	    private double precio;

	    private int duracion; // minutos

	    @ManyToOne
	    @JoinColumn(name = "tipo_servicio_id")
	    private TipoServicio tipoServicio;
	  

}

	package com.cibertec.app.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@ToString(exclude = "reserva") 

@Entity
@Getter
@Setter
@Table(name = "reserva_servicio")
public class ReservaServicio {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int cantidad;
    private double precioTotal;

    @ManyToOne
    @JoinColumn(name = "horario_id")
    private HorarioServicio horario;

    @ManyToOne
    @JoinColumn(name = "reserva_id")
    private Reserva reserva;
    
    @Transient
    private String horaTextoBonita;
}

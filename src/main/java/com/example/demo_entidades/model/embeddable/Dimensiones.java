package com.example.demo_entidades.model.embeddable;

import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

@Embeddable
@Getter
@Setter
public class Dimensiones {
private double alto;
private double ancho;
}

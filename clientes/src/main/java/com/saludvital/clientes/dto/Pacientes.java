package com.saludvital.clientes.dto;

import java.util.Date;

public record Pacientes(Long id, String nombreCompleto, Date fechaCita, String codigo) {
}

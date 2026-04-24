package com.saludvital.clientes.controllers;

import com.saludvital.clientes.dto.Pacientes;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("api/clientes")
public class ClienteController {

    @GetMapping()
    @Operation(
            summary = "Obtener los pacientes",
            description = "Devuelve lista de pacientes"
    )
    @ApiResponse(responseCode = "200", description = "Usuario encontrado")
    @ApiResponse(responseCode = "404", description = "Usuario no encontrado")
    public List<Pacientes> getUserById() {
        List<Pacientes> pacientes =  new ArrayList<>();
        pacientes.add( new Pacientes(1001L,"David Uyaguari", new Date(),"IESS"));
        pacientes.add(new Pacientes(1003L,"David Jimenez", new Date(),"IESS"));
        return  pacientes;
    }

}

package com.banco.clientes.dto;

import com.banco.clientes.model.EstadoCliente;
import com.banco.clientes.model.TipoDocumento;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "DTO de respuesta con información del cliente")
public class ClienteResponseDTO {

    @Schema(description = "ID único del cliente", example = "1")
    private Long id;

    @Schema(description = "Número de documento de identidad", example = "1234567890")
    private String documentoIdentidad;

    @Schema(description = "Tipo de documento", example = "CC")
    private TipoDocumento tipoDocumento;

    @Schema(description = "Nombres del cliente", example = "Juan Carlos")
    private String nombres;

    @Schema(description = "Apellidos del cliente", example = "Pérez González")
    private String apellidos;

    @Schema(description = "Correo electrónico", example = "juan.perez@example.com")
    private String email;

    @Schema(description = "Teléfono", example = "+57 310 123 4567")
    private String telefono;

    @Schema(description = "Fecha de nacimiento", example = "1990-05-15")
    private LocalDate fechaNacimiento;

    @Schema(description = "Estado del cliente", example = "ACTIVO")
    private EstadoCliente estado;

    @Schema(description = "Fecha de creación del registro", example = "2025-12-16T10:30:00")
    private LocalDateTime fechaCreacion;

    @Schema(description = "Fecha de última actualización", example = "2025-12-16T10:30:00")
    private LocalDateTime fechaActualizacion;
}

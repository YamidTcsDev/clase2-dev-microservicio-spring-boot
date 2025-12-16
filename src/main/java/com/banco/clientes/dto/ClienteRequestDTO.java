package com.banco.clientes.dto;

import com.banco.clientes.model.EstadoCliente;
import com.banco.clientes.model.TipoDocumento;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "DTO para crear o actualizar un cliente")
public class ClienteRequestDTO {

    @NotBlank(message = "El documento de identidad es obligatorio")
    @Pattern(regexp = "^\\d{10,15}$", message = "El documento debe contener entre 10 y 15 dígitos")
    @Schema(description = "Número de documento de identidad", example = "1234567890")
    private String documentoIdentidad;

    @NotNull(message = "El tipo de documento es obligatorio")
    @Schema(description = "Tipo de documento de identidad", example = "CC")
    private TipoDocumento tipoDocumento;

    @NotBlank(message = "Los nombres son obligatorios")
    @Size(min = 2, max = 100, message = "Los nombres deben tener entre 2 y 100 caracteres")
    @Schema(description = "Nombres del cliente", example = "Juan Carlos")
    private String nombres;

    @NotBlank(message = "Los apellidos son obligatorios")
    @Size(min = 2, max = 100, message = "Los apellidos deben tener entre 2 y 100 caracteres")
    @Schema(description = "Apellidos del cliente", example = "Pérez González")
    private String apellidos;

    @NotBlank(message = "El email es obligatorio")
    @Email(message = "El email debe tener un formato válido")
    @Schema(description = "Correo electrónico del cliente", example = "juan.perez@example.com")
    private String email;

    @NotBlank(message = "El teléfono es obligatorio")
    @Pattern(regexp = "^\\+57\\s?3\\d{2}\\s?\\d{3}\\s?\\d{4}$", 
             message = "El teléfono debe tener formato colombiano: +57 3XX XXX XXXX")
    @Schema(description = "Teléfono del cliente", example = "+57 310 123 4567")
    private String telefono;

    @NotNull(message = "La fecha de nacimiento es obligatoria")
    @Past(message = "La fecha de nacimiento debe ser en el pasado")
    @Schema(description = "Fecha de nacimiento del cliente", example = "1990-05-15")
    private LocalDate fechaNacimiento;

    @Schema(description = "Estado del cliente (por defecto ACTIVO)", example = "ACTIVO")
    private EstadoCliente estado;
}

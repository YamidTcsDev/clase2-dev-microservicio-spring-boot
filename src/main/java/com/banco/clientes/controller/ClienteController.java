package com.banco.clientes.controller;

import com.banco.clientes.dto.ClienteRequestDTO;
import com.banco.clientes.dto.ClienteResponseDTO;
import com.banco.clientes.model.EstadoCliente;
import com.banco.clientes.model.TipoDocumento;
import com.banco.clientes.service.ClienteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/clientes")
@RequiredArgsConstructor
@Validated
@Tag(name = "Clientes", description = "API para gestión de clientes del sistema bancario")
public class ClienteController {

    private static final Logger log = LoggerFactory.getLogger(ClienteController.class);
    private final ClienteService clienteService;

    @Operation(
        summary = "Crear nuevo cliente",
        description = "Crea un nuevo cliente en el sistema validando documento único, email único y mayor de edad"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Cliente creado exitosamente",
            content = @Content(schema = @Schema(implementation = ClienteResponseDTO.class))),
        @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos"),
        @ApiResponse(responseCode = "409", description = "Documento o email duplicado"),
        @ApiResponse(responseCode = "412", description = "Cliente menor de edad")
    })
    @PostMapping
    public ResponseEntity<ClienteResponseDTO> crearCliente(
            @Valid @RequestBody ClienteRequestDTO clienteRequestDTO) {
        
        log.info("POST /api/clientes - Crear cliente");
        ClienteResponseDTO clienteCreado = clienteService.crearCliente(clienteRequestDTO);
        return new ResponseEntity<>(clienteCreado, HttpStatus.CREATED);
    }

    @Operation(
        summary = "Listar todos los clientes",
        description = "Obtiene lista paginada de clientes con filtros opcionales por estado y tipo de documento"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista de clientes obtenida exitosamente",
            content = @Content(schema = @Schema(implementation = Page.class)))
    })
    @GetMapping
    public ResponseEntity<Page<ClienteResponseDTO>> listarClientes(
            @Parameter(description = "Estado del cliente (ACTIVO, INACTIVO, BLOQUEADO)")
            @RequestParam(required = false) EstadoCliente estado,
            
            @Parameter(description = "Tipo de documento (CC, CE, NIT, PASAPORTE)")
            @RequestParam(required = false) TipoDocumento tipoDocumento,
            
            @Parameter(description = "Número de página (comienza en 0)")
            @RequestParam(defaultValue = "0") int page,
            
            @Parameter(description = "Cantidad de elementos por página")
            @RequestParam(defaultValue = "10") int size,
            
            @Parameter(description = "Campo por el cual ordenar")
            @RequestParam(defaultValue = "id") String sort,
            
            @Parameter(description = "Dirección de ordenamiento (asc o desc)")
            @RequestParam(defaultValue = "asc") String direction) {
        
        log.info("GET /api/clientes - Listar clientes (page={}, size={}, estado={}, tipoDocumento={})", 
            page, size, estado, tipoDocumento);
        
        Sort.Direction sortDirection = direction.equalsIgnoreCase("desc") 
            ? Sort.Direction.DESC : Sort.Direction.ASC;
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortDirection, sort));
        
        Page<ClienteResponseDTO> clientes;
        if (estado != null || tipoDocumento != null) {
            clientes = clienteService.listarClientesPorFiltros(estado, tipoDocumento, pageable);
        } else {
            clientes = clienteService.listarClientes(pageable);
        }
        
        return ResponseEntity.ok(clientes);
    }

    @Operation(
        summary = "Obtener cliente por ID",
        description = "Obtiene los detalles de un cliente específico por su identificador"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Cliente encontrado",
            content = @Content(schema = @Schema(implementation = ClienteResponseDTO.class))),
        @ApiResponse(responseCode = "404", description = "Cliente no encontrado")
    })
    @GetMapping("/{id}")
    public ResponseEntity<ClienteResponseDTO> obtenerClientePorId(
            @Parameter(description = "ID del cliente", required = true)
            @PathVariable Long id) {
        
        log.info("GET /api/clientes/{} - Obtener cliente por ID", id);
        ClienteResponseDTO cliente = clienteService.obtenerClientePorId(id);
        return ResponseEntity.ok(cliente);
    }

    @Operation(
        summary = "Actualizar cliente",
        description = "Actualiza los datos de un cliente existente. No permite cambiar documento ni email"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Cliente actualizado exitosamente",
            content = @Content(schema = @Schema(implementation = ClienteResponseDTO.class))),
        @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos"),
        @ApiResponse(responseCode = "404", description = "Cliente no encontrado"),
        @ApiResponse(responseCode = "412", description = "Cliente menor de edad")
    })
    @PutMapping("/{id}")
    public ResponseEntity<ClienteResponseDTO> actualizarCliente(
            @Parameter(description = "ID del cliente", required = true)
            @PathVariable Long id,
            
            @Valid @RequestBody ClienteRequestDTO clienteRequestDTO) {
        
        log.info("PUT /api/clientes/{} - Actualizar cliente", id);
        ClienteResponseDTO clienteActualizado = clienteService.actualizarCliente(id, clienteRequestDTO);
        return ResponseEntity.ok(clienteActualizado);
    }

    @Operation(
        summary = "Eliminar cliente (lógico)",
        description = "Realiza eliminación lógica del cliente cambiando su estado a INACTIVO"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Cliente eliminado exitosamente"),
        @ApiResponse(responseCode = "404", description = "Cliente no encontrado")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarCliente(
            @Parameter(description = "ID del cliente", required = true)
            @PathVariable Long id) {
        
        log.info("DELETE /api/clientes/{} - Eliminar cliente", id);
        clienteService.eliminarCliente(id);
        return ResponseEntity.noContent().build();
    }
}

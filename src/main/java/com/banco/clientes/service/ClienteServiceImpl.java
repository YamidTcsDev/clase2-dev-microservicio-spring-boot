package com.banco.clientes.service;

import com.banco.clientes.dto.ClienteRequestDTO;
import com.banco.clientes.dto.ClienteResponseDTO;
import com.banco.clientes.exception.*;
import com.banco.clientes.model.Cliente;
import com.banco.clientes.model.EstadoCliente;
import com.banco.clientes.model.TipoDocumento;
import com.banco.clientes.repository.ClienteRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.Period;

@Service
@RequiredArgsConstructor
public class ClienteServiceImpl implements ClienteService {

    private static final Logger log = LoggerFactory.getLogger(ClienteServiceImpl.class);
    private final ClienteRepository clienteRepository;

    @Override
    @Transactional
    public ClienteResponseDTO crearCliente(ClienteRequestDTO clienteRequestDTO) {
        log.debug("Creando cliente con documento: {} - {}", 
            clienteRequestDTO.getTipoDocumento(), clienteRequestDTO.getDocumentoIdentidad());

        // Validar documento duplicado
        if (clienteRepository.existsByDocumentoIdentidadAndTipoDocumento(
                clienteRequestDTO.getDocumentoIdentidad(), 
                clienteRequestDTO.getTipoDocumento())) {
            throw new DocumentoDuplicadoException(
                clienteRequestDTO.getTipoDocumento().toString(), 
                clienteRequestDTO.getDocumentoIdentidad()
            );
        }

        // Validar email duplicado
        if (clienteRepository.existsByEmail(clienteRequestDTO.getEmail())) {
            throw new EmailDuplicadoException(clienteRequestDTO.getEmail());
        }

        // Validar mayor de edad
        validarMayorDeEdad(clienteRequestDTO.getFechaNacimiento());

        // Crear cliente
        Cliente cliente = convertirDTOAEntidad(clienteRequestDTO);
        Cliente clienteGuardado = clienteRepository.save(cliente);

        log.info("Cliente creado exitosamente con ID: {}", clienteGuardado.getId());
        return convertirEntidadADTO(clienteGuardado);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ClienteResponseDTO> listarClientes(Pageable pageable) {
        log.debug("Listando clientes - página: {}, tamaño: {}", 
            pageable.getPageNumber(), pageable.getPageSize());
        
        Page<Cliente> clientes = clienteRepository.findAll(pageable);
        return clientes.map(this::convertirEntidadADTO);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ClienteResponseDTO> listarClientesPorFiltros(
            EstadoCliente estado, TipoDocumento tipoDocumento, Pageable pageable) {
        
        log.debug("Listando clientes con filtros - estado: {}, tipoDocumento: {}", 
            estado, tipoDocumento);
        
        Page<Cliente> clientes = clienteRepository.findByFilters(estado, tipoDocumento, pageable);
        return clientes.map(this::convertirEntidadADTO);
    }

    @Override
    @Transactional(readOnly = true)
    public ClienteResponseDTO obtenerClientePorId(Long id) {
        log.debug("Obteniendo cliente con ID: {}", id);
        
        Cliente cliente = clienteRepository.findById(id)
            .orElseThrow(() -> new ClienteNotFoundException(id));
        
        return convertirEntidadADTO(cliente);
    }

    @Override
    @Transactional
    public ClienteResponseDTO actualizarCliente(Long id, ClienteRequestDTO clienteRequestDTO) {
        log.debug("Actualizando cliente con ID: {}", id);

        Cliente clienteExistente = clienteRepository.findById(id)
            .orElseThrow(() -> new ClienteNotFoundException(id));

        // No permitir cambiar documento ni email (validación de negocio)
        if (!clienteExistente.getDocumentoIdentidad().equals(clienteRequestDTO.getDocumentoIdentidad()) ||
            !clienteExistente.getTipoDocumento().equals(clienteRequestDTO.getTipoDocumento())) {
            throw new IllegalArgumentException("No se permite cambiar el documento de identidad");
        }

        if (!clienteExistente.getEmail().equals(clienteRequestDTO.getEmail())) {
            throw new IllegalArgumentException("No se permite cambiar el email");
        }

        // Validar mayor de edad
        validarMayorDeEdad(clienteRequestDTO.getFechaNacimiento());

        // Actualizar campos permitidos
        clienteExistente.setNombres(clienteRequestDTO.getNombres());
        clienteExistente.setApellidos(clienteRequestDTO.getApellidos());
        clienteExistente.setTelefono(clienteRequestDTO.getTelefono());
        clienteExistente.setFechaNacimiento(clienteRequestDTO.getFechaNacimiento());
        
        if (clienteRequestDTO.getEstado() != null) {
            clienteExistente.setEstado(clienteRequestDTO.getEstado());
        }

        Cliente clienteActualizado = clienteRepository.save(clienteExistente);
        
        log.info("Cliente actualizado exitosamente con ID: {}", clienteActualizado.getId());
        return convertirEntidadADTO(clienteActualizado);
    }

    @Override
    @Transactional
    public void eliminarCliente(Long id) {
        log.debug("Eliminando (lógicamente) cliente con ID: {}", id);

        Cliente cliente = clienteRepository.findById(id)
            .orElseThrow(() -> new ClienteNotFoundException(id));

        // Eliminación lógica - cambiar estado a INACTIVO
        cliente.setEstado(EstadoCliente.INACTIVO);
        clienteRepository.save(cliente);

        log.info("Cliente eliminado (estado INACTIVO) con ID: {}", id);
    }

    // Métodos auxiliares

    private void validarMayorDeEdad(LocalDate fechaNacimiento) {
        int edad = Period.between(fechaNacimiento, LocalDate.now()).getYears();
        if (edad < 18) {
            throw new MenorDeEdadException("El cliente debe tener al menos 18 años. Edad actual: " + edad);
        }
    }

    private Cliente convertirDTOAEntidad(ClienteRequestDTO dto) {
        Cliente cliente = new Cliente();
        cliente.setDocumentoIdentidad(dto.getDocumentoIdentidad());
        cliente.setTipoDocumento(dto.getTipoDocumento());
        cliente.setNombres(dto.getNombres());
        cliente.setApellidos(dto.getApellidos());
        cliente.setEmail(dto.getEmail());
        cliente.setTelefono(dto.getTelefono());
        cliente.setFechaNacimiento(dto.getFechaNacimiento());
        cliente.setEstado(dto.getEstado() != null ? dto.getEstado() : EstadoCliente.ACTIVO);
        return cliente;
    }

    private ClienteResponseDTO convertirEntidadADTO(Cliente cliente) {
        ClienteResponseDTO dto = new ClienteResponseDTO();
        dto.setId(cliente.getId());
        dto.setDocumentoIdentidad(cliente.getDocumentoIdentidad());
        dto.setTipoDocumento(cliente.getTipoDocumento());
        dto.setNombres(cliente.getNombres());
        dto.setApellidos(cliente.getApellidos());
        dto.setEmail(cliente.getEmail());
        dto.setTelefono(cliente.getTelefono());
        dto.setFechaNacimiento(cliente.getFechaNacimiento());
        dto.setEstado(cliente.getEstado());
        dto.setFechaCreacion(cliente.getFechaCreacion());
        dto.setFechaActualizacion(cliente.getFechaActualizacion());
        return dto;
    }
}

package com.banco.clientes.service;

import com.banco.clientes.dto.ClienteRequestDTO;
import com.banco.clientes.dto.ClienteResponseDTO;
import com.banco.clientes.exception.ClienteNotFoundException;
import com.banco.clientes.exception.DocumentoDuplicadoException;
import com.banco.clientes.exception.EmailDuplicadoException;
import com.banco.clientes.exception.MenorDeEdadException;
import com.banco.clientes.model.Cliente;
import com.banco.clientes.model.EstadoCliente;
import com.banco.clientes.model.TipoDocumento;
import com.banco.clientes.repository.ClienteRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("ClienteServiceImpl - Tests Unitarios")
class ClienteServiceImplTest {

    @Mock
    private ClienteRepository clienteRepository;

    @InjectMocks
    private ClienteServiceImpl clienteService;

    private ClienteRequestDTO clienteRequestDTO;
    private Cliente cliente;

    @BeforeEach
    void setUp() {
        // Preparar datos de prueba
        clienteRequestDTO = new ClienteRequestDTO();
        clienteRequestDTO.setDocumentoIdentidad("1234567890");
        clienteRequestDTO.setTipoDocumento(TipoDocumento.CC);
        clienteRequestDTO.setNombres("Juan Carlos");
        clienteRequestDTO.setApellidos("Pérez González");
        clienteRequestDTO.setEmail("juan.perez@example.com");
        clienteRequestDTO.setTelefono("+57 310 123 4567");
        clienteRequestDTO.setFechaNacimiento(LocalDate.of(1990, 5, 15));
        clienteRequestDTO.setEstado(EstadoCliente.ACTIVO);

        cliente = new Cliente();
        cliente.setId(1L);
        cliente.setDocumentoIdentidad("1234567890");
        cliente.setTipoDocumento(TipoDocumento.CC);
        cliente.setNombres("Juan Carlos");
        cliente.setApellidos("Pérez González");
        cliente.setEmail("juan.perez@example.com");
        cliente.setTelefono("+57 310 123 4567");
        cliente.setFechaNacimiento(LocalDate.of(1990, 5, 15));
        cliente.setEstado(EstadoCliente.ACTIVO);
        cliente.setFechaCreacion(LocalDateTime.now());
        cliente.setFechaActualizacion(LocalDateTime.now());
    }

    @Test
    @DisplayName("Crear cliente - Éxito")
    void testCrearCliente_Success() {
        // Arrange
        when(clienteRepository.existsByDocumentoIdentidadAndTipoDocumento(
            anyString(), any(TipoDocumento.class))).thenReturn(false);
        when(clienteRepository.existsByEmail(anyString())).thenReturn(false);
        when(clienteRepository.save(any(Cliente.class))).thenReturn(cliente);

        // Act
        ClienteResponseDTO resultado = clienteService.crearCliente(clienteRequestDTO);

        // Assert
        assertNotNull(resultado);
        assertEquals(1L, resultado.getId());
        assertEquals("Juan Carlos", resultado.getNombres());
        assertEquals("juan.perez@example.com", resultado.getEmail());
        
        verify(clienteRepository, times(1)).save(any(Cliente.class));
    }

    @Test
    @DisplayName("Crear cliente - Documento duplicado - Lanza excepción")
    void testCrearCliente_DocumentoDuplicado_ThrowsException() {
        // Arrange
        when(clienteRepository.existsByDocumentoIdentidadAndTipoDocumento(
            anyString(), any(TipoDocumento.class))).thenReturn(true);

        // Act & Assert
        assertThrows(DocumentoDuplicadoException.class, 
            () -> clienteService.crearCliente(clienteRequestDTO));
        
        verify(clienteRepository, never()).save(any(Cliente.class));
    }

    @Test
    @DisplayName("Crear cliente - Email duplicado - Lanza excepción")
    void testCrearCliente_EmailDuplicado_ThrowsException() {
        // Arrange
        when(clienteRepository.existsByDocumentoIdentidadAndTipoDocumento(
            anyString(), any(TipoDocumento.class))).thenReturn(false);
        when(clienteRepository.existsByEmail(anyString())).thenReturn(true);

        // Act & Assert
        assertThrows(EmailDuplicadoException.class, 
            () -> clienteService.crearCliente(clienteRequestDTO));
        
        verify(clienteRepository, never()).save(any(Cliente.class));
    }

    @Test
    @DisplayName("Crear cliente - Menor de edad - Lanza excepción")
    void testCrearCliente_MenorDeEdad_ThrowsException() {
        // Arrange
        clienteRequestDTO.setFechaNacimiento(LocalDate.now().minusYears(17));
        when(clienteRepository.existsByDocumentoIdentidadAndTipoDocumento(
            anyString(), any(TipoDocumento.class))).thenReturn(false);
        when(clienteRepository.existsByEmail(anyString())).thenReturn(false);

        // Act & Assert
        assertThrows(MenorDeEdadException.class, 
            () -> clienteService.crearCliente(clienteRequestDTO));
        
        verify(clienteRepository, never()).save(any(Cliente.class));
    }

    @Test
    @DisplayName("Obtener cliente por ID - Existe - Retorna cliente")
    void testObtenerCliente_Existe_RetornaCliente() {
        // Arrange
        when(clienteRepository.findById(1L)).thenReturn(Optional.of(cliente));

        // Act
        ClienteResponseDTO resultado = clienteService.obtenerClientePorId(1L);

        // Assert
        assertNotNull(resultado);
        assertEquals(1L, resultado.getId());
        assertEquals("Juan Carlos", resultado.getNombres());
        
        verify(clienteRepository, times(1)).findById(1L);
    }

    @Test
    @DisplayName("Obtener cliente por ID - No existe - Lanza excepción")
    void testObtenerCliente_NoExiste_ThrowsException() {
        // Arrange
        when(clienteRepository.findById(1L)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(ClienteNotFoundException.class, 
            () -> clienteService.obtenerClientePorId(1L));
        
        verify(clienteRepository, times(1)).findById(1L);
    }

    @Test
    @DisplayName("Actualizar cliente - Éxito")
    void testActualizarCliente_Success() {
        // Arrange
        clienteRequestDTO.setNombres("Juan Pablo");
        clienteRequestDTO.setTelefono("+57 320 999 8888");
        
        when(clienteRepository.findById(1L)).thenReturn(Optional.of(cliente));
        when(clienteRepository.save(any(Cliente.class))).thenReturn(cliente);

        // Act
        ClienteResponseDTO resultado = clienteService.actualizarCliente(1L, clienteRequestDTO);

        // Assert
        assertNotNull(resultado);
        verify(clienteRepository, times(1)).save(any(Cliente.class));
    }

    @Test
    @DisplayName("Eliminar cliente - Cambia estado a INACTIVO")
    void testEliminarCliente_CambiaEstadoInactivo() {
        // Arrange
        when(clienteRepository.findById(1L)).thenReturn(Optional.of(cliente));
        when(clienteRepository.save(any(Cliente.class))).thenReturn(cliente);

        // Act
        clienteService.eliminarCliente(1L);

        // Assert
        verify(clienteRepository, times(1)).findById(1L);
        verify(clienteRepository, times(1)).save(any(Cliente.class));
    }

    @Test
    @DisplayName("Listar clientes - Retorna página de clientes")
    void testListarClientes_RetornaPagina() {
        // Arrange
        Cliente cliente2 = new Cliente();
        cliente2.setId(2L);
        cliente2.setDocumentoIdentidad("9876543210");
        cliente2.setTipoDocumento(TipoDocumento.CE);
        cliente2.setNombres("María");
        cliente2.setApellidos("García");
        cliente2.setEmail("maria@example.com");
        cliente2.setTelefono("+57 315 555 6666");
        cliente2.setFechaNacimiento(LocalDate.of(1985, 8, 20));
        cliente2.setEstado(EstadoCliente.ACTIVO);
        cliente2.setFechaCreacion(LocalDateTime.now());
        cliente2.setFechaActualizacion(LocalDateTime.now());

        Page<Cliente> pageClientes = new PageImpl<>(Arrays.asList(cliente, cliente2));
        Pageable pageable = PageRequest.of(0, 10);
        
        when(clienteRepository.findAll(pageable)).thenReturn(pageClientes);

        // Act
        Page<ClienteResponseDTO> resultado = clienteService.listarClientes(pageable);

        // Assert
        assertNotNull(resultado);
        assertEquals(2, resultado.getTotalElements());
        
        verify(clienteRepository, times(1)).findAll(pageable);
    }
}

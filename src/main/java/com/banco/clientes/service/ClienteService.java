package com.banco.clientes.service;

import com.banco.clientes.dto.ClienteRequestDTO;
import com.banco.clientes.dto.ClienteResponseDTO;
import com.banco.clientes.model.EstadoCliente;
import com.banco.clientes.model.TipoDocumento;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ClienteService {

    ClienteResponseDTO crearCliente(ClienteRequestDTO clienteRequestDTO);

    Page<ClienteResponseDTO> listarClientes(Pageable pageable);

    Page<ClienteResponseDTO> listarClientesPorFiltros(
        EstadoCliente estado, TipoDocumento tipoDocumento, Pageable pageable);

    ClienteResponseDTO obtenerClientePorId(Long id);

    ClienteResponseDTO actualizarCliente(Long id, ClienteRequestDTO clienteRequestDTO);

    void eliminarCliente(Long id);
}

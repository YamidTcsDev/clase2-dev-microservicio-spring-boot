package com.banco.clientes.repository;

import com.banco.clientes.model.Cliente;
import com.banco.clientes.model.EstadoCliente;
import com.banco.clientes.model.TipoDocumento;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long> {

    Optional<Cliente> findByDocumentoIdentidadAndTipoDocumento(
        String documentoIdentidad, TipoDocumento tipoDocumento);

    Optional<Cliente> findByEmail(String email);

    boolean existsByDocumentoIdentidadAndTipoDocumento(
        String documentoIdentidad, TipoDocumento tipoDocumento);

    boolean existsByEmail(String email);

    Page<Cliente> findByEstado(EstadoCliente estado, Pageable pageable);

    Page<Cliente> findByTipoDocumento(TipoDocumento tipoDocumento, Pageable pageable);

    @Query("SELECT c FROM Cliente c WHERE " +
           "(:estado IS NULL OR c.estado = :estado) AND " +
           "(:tipoDocumento IS NULL OR c.tipoDocumento = :tipoDocumento)")
    Page<Cliente> findByFilters(
        @Param("estado") EstadoCliente estado,
        @Param("tipoDocumento") TipoDocumento tipoDocumento,
        Pageable pageable
    );
}

package com.mastermotos.mastermotos_back.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.mastermotos.mastermotos_back.entities.MarcaRespuesto;
import com.mastermotos.mastermotos_back.entities.Proveedor;
import com.mastermotos.mastermotos_back.repositories.MarcaRepuestoRepository;
import com.mastermotos.mastermotos_back.repositories.ProveedorRepository;


@Service
public class MarcaRepuestoServiceImpl implements MarcaRepuestoService {

    private final MarcaRepuestoRepository marcaRepuestoRepository;
    private final ProveedorRepository proveedorRepository;
    public MarcaRepuestoServiceImpl(MarcaRepuestoRepository MarcaReRepository, 
        ProveedorRepository proveedorRepository){
        this.marcaRepuestoRepository = MarcaReRepository;
        this.proveedorRepository = proveedorRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<MarcaRespuesto> findAll() {
        return marcaRepuestoRepository.findAll();
    }

    @Override
    @Transactional
    public String save(MarcaRespuesto marcaRepuesto) {
        if (marcaRepuesto.getProveedor() == null ||
        marcaRepuesto.getProveedor().isEmpty()) {
        return "Debe seleccionar al menos un proveedor";
    }
    for (Proveedor proveedor : marcaRepuesto.getProveedor()) {
        Proveedor proveedorBD = proveedorRepository
                .findById(proveedor.getIdproveedor())
                .orElse(null);
        if (proveedorBD == null) {
            return "El proveedor no existe";
        }
        if (!proveedorBD.isEstado()) {
            return "El proveedor seleccionado está inactivo";
        }
    }
    marcaRepuestoRepository.save(marcaRepuesto);
    return "Marca de repuesto registrada correctamente";
    }

    @Override
    public MarcaRespuesto findById(Long id) {
       return this.marcaRepuestoRepository.findById(id)
        .orElseThrow(() -> new ResponseStatusException(
            HttpStatus.NOT_FOUND,
            "La marca de repuesto con ID " + id + " no existe"
        ));
    }

    @Override
@Transactional(readOnly = true)
public List<MarcaRespuesto> findByProveedor(Long idproveedor) {
    return this.marcaRepuestoRepository
        .findDistinctByProveedor_IdproveedorAndEstadoTrue(idproveedor);
}

    @Override
    public String deleteById(Long id) {
        String resultado= null;
       boolean existe = this.marcaRepuestoRepository.existsById(id);
        System.out.println(existe);
        if (!existe) {
            resultado = "Marca de repuesto no encontrada";
        } else{
          this.marcaRepuestoRepository.deleteById(id);
          resultado = "Se elimino correctamente";
        }
        return resultado;
    }

    @Override 
        public MarcaRespuesto Update(MarcaRespuesto marcaRepuesto){
        MarcaRespuesto marcaBD = marcaRepuestoRepository
            .findById(marcaRepuesto.getIdmarcarepuesto())
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "La marca de repuesto no existe"
            ));
        if (!marcaBD.isEstado()) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "No se puede actualizar una marca de repuesto inactiva"
            );
        }
        if (marcaRepuesto.getNombre() == null ||
            marcaRepuesto.getNombre().trim().isEmpty()) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "El nombre de la marca es obligatorio"
            );
        }

        // Conservar los proveedores anteriores
        List<Proveedor> proveedoresActuales = marcaBD.getProveedor();

        if (proveedoresActuales == null) {
            proveedoresActuales = new ArrayList<>();
        }

        // Agregar únicamente los proveedores nuevos
        if (marcaRepuesto.getProveedor() != null) {
            for (Proveedor proveedor : marcaRepuesto.getProveedor()) {
                if (proveedor == null || proveedor.getIdproveedor() == null) {
                    throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Debe seleccionar un proveedor válido"
                    );
                }
                boolean yaExiste = proveedoresActuales.stream()
                    .anyMatch(p -> p.getIdproveedor()
                        .equals(proveedor.getIdproveedor()));

                if (yaExiste) {
                    continue;
                }
                Proveedor proveedorBD = proveedorRepository
                    .findById(proveedor.getIdproveedor())
                    .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "El proveedor no existe"
                    ));

                if (!proveedorBD.isEstado()) {
                    throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "El proveedor seleccionado está inactivo"
                    );
                }
                proveedoresActuales.add(proveedorBD);
            }
        }
        if (proveedoresActuales.isEmpty()) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "La marca debe tener al menos un proveedor"
            );
        }
        marcaBD.setNombre(marcaRepuesto.getNombre().trim());
        marcaBD.setProveedor(proveedoresActuales);
        return marcaRepuestoRepository.save(marcaBD);
    }

    @Override
    public List<MarcaRespuesto> findByEstadoTrue() {
        return this.marcaRepuestoRepository.findByEstadoTrue();
    }

    @Override
    public String Delete(Long id) {
       MarcaRespuesto existe = this.marcaRepuestoRepository.findById(id)
        .orElseThrow(()-> new RuntimeException("Marca de repuesto no encontrada"));
        existe.setEstado(false);
        marcaRepuestoRepository.save(existe);
        return "Marca de repuesto desactivada correctamente";
    }
    
}

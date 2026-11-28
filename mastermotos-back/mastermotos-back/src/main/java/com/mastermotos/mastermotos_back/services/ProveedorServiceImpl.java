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
public class ProveedorServiceImpl implements ProveedorService {

    private final ProveedorRepository proveedorRepository;
    private final MarcaRepuestoRepository marcaRepuestoRepository;
    public ProveedorServiceImpl(ProveedorRepository proveeRepository, 
        MarcaRepuestoRepository MarcaReRepository){
        this.proveedorRepository = proveeRepository;
        this.marcaRepuestoRepository = MarcaReRepository;
    }

@Override
@Transactional
public List<Proveedor> findAll() {
  return proveedorRepository.findAll();
}
    
@Override
@Transactional
public String save(Proveedor proveedor) {
    List<MarcaRespuesto> marcasSeleccionadas = new ArrayList<>();

    // Si se seleccionaron marcas, se validan y se preparan las relaciones
    if (proveedor.getMarcaRespuestos() != null &&
        !proveedor.getMarcaRespuestos().isEmpty()) {

        for (MarcaRespuesto marca : proveedor.getMarcaRespuestos()) {

            MarcaRespuesto marcaBD = marcaRepuestoRepository
                .findById(marca.getIdmarcarepuesto())
                .orElse(null);

            if (marcaBD == null) {
                return "La marca de repuesto no existe";
            }

            if (!marcaBD.isEstado()) {
                return "La marca de repuesto seleccionada está inactiva";
            }

            marcasSeleccionadas.add(marcaBD);
        }
    }

    // Guardar primero el proveedor
    proveedor.setMarcaRespuestos(null);
    Proveedor proveedorGuardado = proveedorRepository.save(proveedor);

    // Si hay marcas seleccionadas, crear las relaciones
    for (MarcaRespuesto marca : marcasSeleccionadas) {

        List<Proveedor> proveedores = marca.getProveedor();

        if (proveedores == null) {
            proveedores = new ArrayList<>();
        }

        proveedores.add(proveedorGuardado);
        marca.setProveedor(proveedores);

        marcaRepuestoRepository.save(marca);
    }

    return "Proveedor registrado correctamente";
}

        @Override
        public Proveedor findById(Long id) {
           return this.proveedorRepository.findById(id)
        .orElseThrow(() -> new ResponseStatusException(
            HttpStatus.NOT_FOUND,
            "El proveedor con ID " + id + " no existe"
        ));
        
        }

        @Override
        public String deleteById(Long id) {
             String resultado = null;
       boolean existe = this.proveedorRepository.existsById(id);
        System.out.println(existe);
        if (!existe) {
            resultado = "Proveedor no encontrado";
        } else{
          this.proveedorRepository.deleteById(id);
          resultado = "Se elimino correctamente";
        }
        return resultado;
        }

    @Override 
        public Proveedor Update(Proveedor proveedor){
    Proveedor proveedorBD = proveedorRepository
        .findById(proveedor.getIdproveedor())
        .orElseThrow(() -> new ResponseStatusException(
            HttpStatus.NOT_FOUND,
            "El proveedor no existe"
        ));

    if (!proveedorBD.isEstado()) {
        throw new ResponseStatusException(
            HttpStatus.BAD_REQUEST,
            "No se puede actualizar un proveedor inactivo"
        );
    }

    if (proveedor.getNombre() == null ||
        proveedor.getNombre().trim().isEmpty()) {
        throw new ResponseStatusException(
            HttpStatus.BAD_REQUEST,
            "El nombre del proveedor es obligatorio"
        );
    }

    List<MarcaRespuesto> marcasActuales = proveedorBD.getMarcaRespuestos();

    if (marcasActuales == null) {
        marcasActuales = new ArrayList<>();
    }

    if (proveedor.getMarcaRespuestos() != null) {

        for (MarcaRespuesto marcaRespuesto : proveedor.getMarcaRespuestos()) {

            if (marcaRespuesto == null ||
                marcaRespuesto.getIdmarcarepuesto() == null) {
                throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Debe seleccionar una marca de repuesto válida"
                );
            }

            boolean yaExiste = marcasActuales.stream()
                .anyMatch(p -> p.getIdmarcarepuesto()
                    .equals(marcaRespuesto.getIdmarcarepuesto()));

            if (yaExiste) {
                continue;
            }

            MarcaRespuesto marcaBD = marcaRepuestoRepository
                .findById(marcaRespuesto.getIdmarcarepuesto())
                .orElseThrow(() -> new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "La marca de repuesto no existe"
                ));

            if (!marcaBD.isEstado()) {
                throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "La marca de repuesto seleccionada está inactiva"
                );
            }

            // Actualizar el lado propietario de la relación
            List<Proveedor> proveedoresActuales = marcaBD.getProveedor();

            if (proveedoresActuales == null) {
                proveedoresActuales = new ArrayList<>();
            }

            boolean proveedorExiste = proveedoresActuales.stream()
                .anyMatch(p -> p.getIdproveedor()
                    .equals(proveedorBD.getIdproveedor()));

            if (!proveedorExiste) {
                proveedoresActuales.add(proveedorBD);
            }

            marcaBD.setProveedor(proveedoresActuales);
            marcaRepuestoRepository.save(marcaBD);

            marcasActuales.add(marcaBD);
        }
    }

    proveedorBD.setNombre(proveedor.getNombre().trim());
    proveedorBD.setMarcaRespuestos(marcasActuales);

    return proveedorRepository.save(proveedorBD);
    }

    @Override
    public List<Proveedor> findByEstadoTrue() {
        return this.proveedorRepository.findByEstadoTrue();
    }

    @Override
    public String Delete(Long id) {
        Proveedor existe = this.proveedorRepository.findById(id)
        .orElseThrow(()-> new RuntimeException("Proveedor no encontrada"));
        existe.setEstado(false);
        proveedorRepository.save(existe);
        return "Proveedor desactivada correctamente";
    }

}

package com.mastermotos.mastermotos_back.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.mastermotos.mastermotos_back.entities.Categoria;
import com.mastermotos.mastermotos_back.entities.TipoProducto;
import com.mastermotos.mastermotos_back.repositories.CategoriaRepository;
import com.mastermotos.mastermotos_back.repositories.TipoProductoRepository;


@Service 
public class TipoProductoServiceImpl implements TipoProductoService{

    private final TipoProductoRepository TipoProductoRep;
    private final CategoriaRepository categoriaRepository;
    public TipoProductoServiceImpl(TipoProductoRepository tipoProductoRepository,
        CategoriaRepository categoriaRepository){
        this.TipoProductoRep = tipoProductoRepository;
        this.categoriaRepository = categoriaRepository;
    }

    @Override
    @Transactional
    public String save(TipoProducto tipoProducto) {
        if (tipoProducto.getCategoria() == null ||
        tipoProducto.getCategoria().isEmpty()) {
        return "Debe seleccionar una categoria";
    }
    for (Categoria categoria : tipoProducto.getCategoria()) {
        Categoria categoriaBD = categoriaRepository
                .findById(categoria.getIdCategoria())
                .orElse(null);
        if (categoriaBD == null) {
            return "La categoria no existe";
        }
        if (!categoriaBD.isEstado()) {
            return "La categoria seleccionada está inactiva";
        }
    }
    TipoProductoRep.save(tipoProducto);
    return "Tipo producto registrada correctamente";
    }

    @Override
    @Transactional(readOnly = true)
    public List<TipoProducto> findAll() {
        return this.TipoProductoRep.findAll();
    }

    @Override
    public TipoProducto findById(Long id) {
        return this.TipoProductoRep.findById(id)
        .orElseThrow(() -> new ResponseStatusException(
            HttpStatus.NOT_FOUND,
            "El tipo producto con ID " + id + " no existe"
        ));
    }

    @Override
@Transactional(readOnly = true)
public List<TipoProducto> findByCategoria(int idcategoria) {
    return this.TipoProductoRep
        .findDistinctByCategoria_Idcategoria(idcategoria);
}

    @Override
    public String deleteById(Long id) {
        String resultado = null;
       boolean existe = this.TipoProductoRep.existsById(id);
        System.out.println(existe);
        if (!existe) {
            resultado = "Tipo producto no encontrado";
        } else{
          this.TipoProductoRep.deleteById(id);
          resultado = "Se elimino correctamente";
        }
        return resultado;
    }

    @Override
    public TipoProducto Update(TipoProducto tipoProducto) {
    TipoProducto tipoProductoBD = TipoProductoRep
        .findById(tipoProducto.getIdtipoproducto())
        .orElseThrow(() -> new ResponseStatusException(
            HttpStatus.NOT_FOUND,
            "El tipo de producto no existe"
        ));

    if (tipoProducto.getNombre() == null ||
        tipoProducto.getNombre().trim().isEmpty()) {
        throw new ResponseStatusException(
            HttpStatus.BAD_REQUEST,
            "El nombre del tipo de producto es obligatorio"
        );
    }

    // Conservar las categorías anteriores
    List<Categoria> categoriasActuales = tipoProductoBD.getCategoria();

    if (categoriasActuales == null) {
        categoriasActuales = new ArrayList<>();
    }

    // Agregar únicamente las categorías nuevas
    if (tipoProducto.getCategoria() != null) {

        for (Categoria categoria : tipoProducto.getCategoria()) {

            if (categoria == null || categoria.getIdCategoria() <= 0) {
                throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Debe seleccionar una categoría válida"
                );
            }

            boolean yaExiste = categoriasActuales.stream()
                .anyMatch(c -> c.getIdCategoria()== categoria.getIdCategoria());

            if (yaExiste) {
                continue;
            }

            Categoria categoriaBD = categoriaRepository
                .findById(categoria.getIdCategoria())
                .orElseThrow(() -> new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "La categoría no existe"
                ));

            if (!categoriaBD.isEstado()) {
                throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "La categoría seleccionada está inactiva"
                );
            }

            categoriasActuales.add(categoriaBD);
        }
    }

    if (categoriasActuales.isEmpty()) {
        throw new ResponseStatusException(
            HttpStatus.BAD_REQUEST,
            "El tipo de producto debe tener al menos una categoría"
        );
    }

    tipoProductoBD.setNombre(tipoProducto.getNombre().trim());
    tipoProductoBD.setCategoria(categoriasActuales);

    return TipoProductoRep.save(tipoProductoBD);
    }

}

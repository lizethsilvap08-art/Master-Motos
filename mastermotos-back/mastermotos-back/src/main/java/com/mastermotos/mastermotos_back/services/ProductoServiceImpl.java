package com.mastermotos.mastermotos_back.services;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.mastermotos.mastermotos_back.entities.Categoria;
import com.mastermotos.mastermotos_back.entities.Color;
import com.mastermotos.mastermotos_back.entities.MarcaMoto;
import com.mastermotos.mastermotos_back.entities.MarcaRespuesto;
import com.mastermotos.mastermotos_back.entities.ModeloMoto;
import com.mastermotos.mastermotos_back.entities.Posicion;
import com.mastermotos.mastermotos_back.entities.Producto;
import com.mastermotos.mastermotos_back.entities.Proveedor;
import com.mastermotos.mastermotos_back.entities.TipoProducto;
import com.mastermotos.mastermotos_back.repositories.CategoriaRepository;
import com.mastermotos.mastermotos_back.repositories.ColorRepository;
import com.mastermotos.mastermotos_back.repositories.MarcaMotoRepository;
import com.mastermotos.mastermotos_back.repositories.MarcaRepuestoRepository;
import com.mastermotos.mastermotos_back.repositories.ModeloMotoRepository;
import com.mastermotos.mastermotos_back.repositories.PosicionRepository;
import com.mastermotos.mastermotos_back.repositories.ProductoRepository;
import com.mastermotos.mastermotos_back.repositories.ProveedorRepository;
import com.mastermotos.mastermotos_back.repositories.TipoProductoRepository;

@Service 
public class ProductoServiceImpl implements ProductoService{

private final ProductoRepository ProductoRep;
private final CategoriaRepository categoriaRepository;
private final TipoProductoRepository tipoProductoRepository;
private final ProveedorRepository proveedorRepository;
private final MarcaRepuestoRepository marcaRepuestoRepository;
private final MarcaMotoRepository marcaMotoRepository;
private final ModeloMotoRepository modeloMotoRepository;
private final ColorRepository colorRepository;
private final PosicionRepository posicionRepository;

public ProductoServiceImpl(
    ProductoRepository productoRepository,
    CategoriaRepository categoriaRepository,
    TipoProductoRepository tipoProductoRepository,
    ProveedorRepository proveedorRepository,
    MarcaRepuestoRepository marcaRepuestoRepository,
    MarcaMotoRepository marcaMotoRepository,
    ModeloMotoRepository modeloMotoRepository,
    ColorRepository colorRepository,
    PosicionRepository posicionRepository
) {
    this.ProductoRep = productoRepository;
    this.categoriaRepository = categoriaRepository;
    this.tipoProductoRepository = tipoProductoRepository;
    this.proveedorRepository = proveedorRepository;
    this.marcaRepuestoRepository = marcaRepuestoRepository;
    this.marcaMotoRepository = marcaMotoRepository;
    this.modeloMotoRepository = modeloMotoRepository;
    this.colorRepository = colorRepository;
    this.posicionRepository = posicionRepository;
}

    @Override
    @Transactional
    public Producto save(Producto producto) {
       validarProducto(producto);

    System.out.println("Código en servicio: " + producto.getCodigoProducto());

    Producto guardado = this.ProductoRep.save(producto);

    System.out.println("Código guardado: " + guardado.getCodigoProducto());

    return guardado;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Producto> findAll() {
        return this.ProductoRep.findAll();
    }

    @Override
    public List<Producto> findByEstadoTrue() {
        return this.ProductoRep.findByEstadoTrue();
    }

    @Override
    public Producto findById(Long id) {
        return this.ProductoRep.findById(id)
        .orElseThrow(() -> new ResponseStatusException(
            HttpStatus.NOT_FOUND,
            "El producto con ID " + id + " no existe"
        ));
    }

    @Override
    public String deleteById(Long id) {
        String resultado = null;
       boolean existe = this.ProductoRep.existsById(id);
        System.out.println(existe);
        if (!existe) {
            resultado = "Producto no encontrado";
        } else{
          this.ProductoRep.deleteById(id);
          resultado = "Se elimino correctamente";
        }
        return resultado;
    }

    @Override
    public Producto Update(Producto producto) {
    // Buscar el producto existente
    Producto productoExistente = this.ProductoRep.findById(producto.getIdProducto())
        .orElseThrow(() -> new ResponseStatusException(
            HttpStatus.NOT_FOUND, "El producto no existe"
        ));

    // Validar código
    if (producto.getCodigoProducto() == null ||
        producto.getCodigoProducto().isBlank()) {
        throw new ResponseStatusException(
            HttpStatus.BAD_REQUEST,
            "El código del producto es obligatorio"
        );
    }

    // Validar precio de entrada
    if (producto.getPrecioEntrada() == null ||
        producto.getPrecioEntrada().compareTo(BigDecimal.ZERO) <= 0) {
        throw new ResponseStatusException(
            HttpStatus.BAD_REQUEST,
            "El precio de entrada debe ser mayor que cero"
        );
    }

    // Validar precio de salida
    if (producto.getPrecioSalida() == null ||
        producto.getPrecioSalida().compareTo(producto.getPrecioEntrada()) <= 0) {
        throw new ResponseStatusException(
            HttpStatus.BAD_REQUEST,
            "El precio de salida debe ser mayor que el precio de entrada"
        );
    }

    // Validar cantidades
    if (producto.getCantidad() < 0 ||
        producto.getCantidadMinima() < 0) {
        throw new ResponseStatusException(
            HttpStatus.BAD_REQUEST,
            "Las cantidades no pueden ser negativas"
        );
    }
    // Actualizar únicamente los campos permitidos
    productoExistente.setCodigoProducto(producto.getCodigoProducto());
    productoExistente.setPrecioEntrada(producto.getPrecioEntrada());
    productoExistente.setPrecioSalida(producto.getPrecioSalida());
    productoExistente.setCantidad(producto.getCantidad());
    productoExistente.setCantidadMinima(producto.getCantidadMinima());
    productoExistente.setMedidas(producto.getMedidas());
    productoExistente.setDescripcion(producto.getDescripcion());

    return this.ProductoRep.save(productoExistente);
    }

    @Override
    public String Delete(Long id) {
        Producto existe = this.ProductoRep.findById(id)
        .orElseThrow(()-> new RuntimeException("Producto no encontrado"));
        existe.setEstado(false);
        ProductoRep.save(existe);
        return "Producto desactivado correctamente";
    }




    private void validarProducto(Producto producto) {

    // Validar código
    if (producto.getCodigoProducto() == null ||
        producto.getCodigoProducto().isBlank()) {
        throw new ResponseStatusException(
            HttpStatus.BAD_REQUEST,
            "El código del producto es obligatorio"
        );
    }

    // Validar precios
    if (producto.getPrecioEntrada() == null ||
        producto.getPrecioEntrada().compareTo(BigDecimal.ZERO) <= 0) {
        throw new ResponseStatusException(
            HttpStatus.BAD_REQUEST,
            "El precio de entrada debe ser mayor que cero"
        );
    }

    if (producto.getPrecioSalida() == null ||
        producto.getPrecioSalida().compareTo(producto.getPrecioEntrada()) <= 0) {
        throw new ResponseStatusException(
            HttpStatus.BAD_REQUEST,
            "El precio de salida debe ser mayor que el precio de entrada"
        );
    }

    // Validar cantidades
    if (producto.getCantidad() < 0 || producto.getCantidadMinima() < 0) {
        throw new ResponseStatusException(
            HttpStatus.BAD_REQUEST,
            "Las cantidades no pueden ser negativas"
        );
    }

    // Validar categoría
    if (producto.getCategoria() == null ||
    producto.getCategoria().getIdCategoria() <= 0) {
        throw new ResponseStatusException(
            HttpStatus.BAD_REQUEST,
            "Debe seleccionar una categoría"
        );
    }

    Categoria categoria = categoriaRepository.findById(
        producto.getCategoria().getIdCategoria()
    ).orElseThrow(() -> new ResponseStatusException(
        HttpStatus.NOT_FOUND, "La categoría no existe"
    ));

    if (!categoria.isEstado()) {
        throw new ResponseStatusException(
            HttpStatus.BAD_REQUEST,
            "La categoría seleccionada está inactiva"
        );
    }

    producto.setCategoria(categoria);

    // Validar tipo de producto
    if (producto.getTipoProducto() == null ||
        producto.getTipoProducto().getIdtipoproducto() == null) {
        throw new ResponseStatusException(
            HttpStatus.BAD_REQUEST,
            "Debe seleccionar un tipo de producto"
        );
    }

    TipoProducto tipoProducto = tipoProductoRepository.findById(
        producto.getTipoProducto().getIdtipoproducto()
    ).orElseThrow(() -> new ResponseStatusException(
        HttpStatus.NOT_FOUND, "El tipo de producto no existe"
    ));

    boolean tipoRelacionado = tipoProductoRepository
        .findDistinctByCategoria_Idcategoria(categoria.getIdCategoria())
        .stream()
        .anyMatch(tipo -> tipo.getIdtipoproducto()
            .equals(tipoProducto.getIdtipoproducto()));

    if (!tipoRelacionado) {
        throw new ResponseStatusException(
            HttpStatus.BAD_REQUEST,
            "El tipo de producto no pertenece a la categoría seleccionada"
        );
    }

    producto.setTipoProducto(tipoProducto);

    // Validar proveedor
    if (producto.getProveedor() == null ||
        producto.getProveedor().getIdproveedor() == null) {
        throw new ResponseStatusException(
            HttpStatus.BAD_REQUEST,
            "Debe seleccionar un proveedor"
        );
    }

    Proveedor proveedor = proveedorRepository.findById(
        producto.getProveedor().getIdproveedor()
    ).orElseThrow(() -> new ResponseStatusException(
        HttpStatus.NOT_FOUND, "El proveedor no existe"
    ));

    if (!proveedor.isEstado()) {
        throw new ResponseStatusException(
            HttpStatus.BAD_REQUEST,
            "El proveedor seleccionado está inactivo"
        );
    }

    producto.setProveedor(proveedor);

    // Validar marca de repuesto
    if (producto.getMarcaRepuesto() == null ||
        producto.getMarcaRepuesto().getIdmarcarepuesto() == null) {
        throw new ResponseStatusException(
            HttpStatus.BAD_REQUEST,
            "Debe seleccionar una marca de repuesto"
        );
    }

    MarcaRespuesto marcaRepuesto = marcaRepuestoRepository.findById(
        producto.getMarcaRepuesto().getIdmarcarepuesto()
    ).orElseThrow(() -> new ResponseStatusException(
        HttpStatus.NOT_FOUND, "La marca de repuesto no existe"
    ));

    boolean marcaRelacionada = marcaRepuestoRepository
        .findDistinctByProveedor_IdproveedorAndEstadoTrue(proveedor.getIdproveedor())
        .stream()
        .anyMatch(marca -> marca.getIdmarcarepuesto()
            .equals(marcaRepuesto.getIdmarcarepuesto()));

    if (!marcaRelacionada) {
        throw new ResponseStatusException(
            HttpStatus.BAD_REQUEST,
            "La marca de repuesto no está activa o no pertenece al proveedor seleccionado"
        );
    }

    producto.setMarcaRepuesto(marcaRepuesto);

    // Validar marca de moto
    if (producto.getModeloMoto() == null ||
        producto.getModeloMoto().getMarcaMoto() == null ||
        producto.getModeloMoto().getMarcaMoto().getIdmarcamoto() == 0) {
        throw new ResponseStatusException(
            HttpStatus.BAD_REQUEST,
            "Debe seleccionar una marca de moto"
        );
    }

    MarcaMoto marcaMoto = marcaMotoRepository.findById(
        producto.getModeloMoto().getMarcaMoto().getIdmarcamoto()
    ).orElseThrow(() -> new ResponseStatusException(
        HttpStatus.NOT_FOUND, "La marca de moto no existe"
    ));

    if (!marcaMoto.isEstado()) {
        throw new ResponseStatusException(
            HttpStatus.BAD_REQUEST,
            "La marca de moto seleccionada está inactiva"
        );
    }

    // Validar modelo de moto
    if (producto.getModeloMoto().getIdmodelomoto() == null) {
        throw new ResponseStatusException(
            HttpStatus.BAD_REQUEST,
            "Debe seleccionar un modelo de moto"
        );
    }

    ModeloMoto modeloMoto = modeloMotoRepository.findById(
        producto.getModeloMoto().getIdmodelomoto()
    ).orElseThrow(() -> new ResponseStatusException(
        HttpStatus.NOT_FOUND, "El modelo de moto no existe"
    ));

    boolean modeloRelacionado = modeloMotoRepository
        .findByMarcaMoto_IdmarcamotoAndEstadoTrue(marcaMoto.getIdmarcamoto())
        .stream()
        .anyMatch(modelo -> modelo.getIdmodelomoto()
            .equals(modeloMoto.getIdmodelomoto()));

    if (!modeloRelacionado) {
        throw new ResponseStatusException(
            HttpStatus.BAD_REQUEST,
            "El modelo de moto no está activo o no pertenece a la marca seleccionada"
        );
    }

    producto.setModeloMoto(modeloMoto);

    // Validar color
    if (producto.getColor() == null ||
    producto.getColor().getIdcolor() <= 0) {
    throw new ResponseStatusException(
        HttpStatus.BAD_REQUEST,
        "Debe seleccionar un color"
    );
}

    Color color = colorRepository.findById(
        producto.getColor().getIdcolor()
    ).orElseThrow(() -> new ResponseStatusException(
        HttpStatus.NOT_FOUND, "El color no existe"
    ));

    producto.setColor(color);

    // Validar posición
if (producto.getPosicion() == null ||
    producto.getPosicion().getIdposicion() <= 0) {
    throw new ResponseStatusException(
        HttpStatus.BAD_REQUEST,
        "Debe seleccionar una posición"
    );
}

    Posicion posicion = posicionRepository.findById(
        producto.getPosicion().getIdposicion()
    ).orElseThrow(() -> new ResponseStatusException(
        HttpStatus.NOT_FOUND, "La posición no existe"
    ));

    producto.setPosicion(posicion);
}

}

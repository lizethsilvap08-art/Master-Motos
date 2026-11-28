package com.mastermotos.mastermotos_back.entities;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "producto")
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idproducto;

    @Column(name = "codigoproducto", nullable = false, length = 100)
    private String codigoProducto;

    @ManyToOne
    @JoinColumn(name = "idcategoria", nullable = false)
    private Categoria categoria;

    @ManyToOne
    @JoinColumn(name = "idtipoproducto", nullable = false)
    private TipoProducto tipoProducto;

    @Column(name = "precioentrada", nullable = false, precision = 18, scale = 0)
    private BigDecimal precioEntrada;

    @Column(name = "preciosalida", nullable = false, precision = 18, scale = 0)
    private BigDecimal precioSalida;

    @Column(name = "cantidad", nullable = false)
    private int cantidad;

    @Column(name = "cantidadminima", nullable = false)
    private int cantidadMinima;

    @ManyToOne
    @JoinColumn(name = "idproveedor", nullable = false)
    private Proveedor proveedor;

    @ManyToOne
    @JoinColumn(name = "idmarcarepuesto", nullable = false)
    private MarcaRespuesto marcaRepuesto;

    @ManyToOne
    @JoinColumn(name = "idmodelomoto", nullable = false)
    private ModeloMoto modeloMoto;

    @Column(name = "medidas", length = 200)
    private String medidas;

    @ManyToOne
    @JoinColumn(name = "idcolor", nullable = false)
    private Color color;

    @ManyToOne
    @JoinColumn(name = "idposicion", nullable = false)
    private Posicion posicion;

    @Column(name = "descripcion", length = 500)
    private String descripcion;

    @Column(name = "estado", nullable = false)
    private boolean estado;

    public Producto() {
    }

    public Long getIdProducto() {
        return idproducto;
    }

    public void setIdProducto(Long idproducto) {
        this.idproducto = idproducto;
    }

    public String getCodigoProducto() {
        return codigoProducto;
    }

    public void setCodigoProducto(String codigoProducto) {
        this.codigoProducto = codigoProducto;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public TipoProducto getTipoProducto() {
        return tipoProducto;
    }

    public void setTipoProducto(TipoProducto tipoProducto) {
        this.tipoProducto = tipoProducto;
    }

    public BigDecimal getPrecioEntrada() {
        return precioEntrada;
    }

    public void setPrecioEntrada(BigDecimal precioEntrada) {
        this.precioEntrada = precioEntrada;
    }

    public BigDecimal getPrecioSalida() {
        return precioSalida;
    }

    public void setPrecioSalida(BigDecimal precioSalida) {
        this.precioSalida = precioSalida;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public int getCantidadMinima() {
        return cantidadMinima;
    }

    public void setCantidadMinima(int cantidadMinima) {
        this.cantidadMinima = cantidadMinima;
    }

    public Proveedor getProveedor() {
        return proveedor;
    }

    public void setProveedor(Proveedor proveedor) {
        this.proveedor = proveedor;
    }

    public MarcaRespuesto getMarcaRepuesto() {
        return marcaRepuesto;
    }

    public void setMarcaRepuesto(MarcaRespuesto marcaRepuesto) {
        this.marcaRepuesto = marcaRepuesto;
    }

    public ModeloMoto getModeloMoto() {
        return modeloMoto;
    }

    public void setModeloMoto(ModeloMoto modeloMoto) {
        this.modeloMoto = modeloMoto;
    }

    public String getMedidas() {
        return medidas;
    }

    public void setMedidas(String medidas) {
        this.medidas = medidas;
    }

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        this.color = color;
    }

    public Posicion getPosicion() {
        return posicion;
    }

    public void setPosicion(Posicion posicion) {
        this.posicion = posicion;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }
    
}

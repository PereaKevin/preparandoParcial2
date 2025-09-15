package org.example.modelos;

public class Pokemon {
    private Integer id;              // Número único del producto
    private String nombre;       // Nombre del Pokemon (ej: Pikachu)
    private String tipoProducto; // Qué tipo de producto es (Peluche, Carta, Pokemon vivo)
    private Double precio;       // Cuánto cuesta el producto
    private String tipoPokemon;  // Tipo de Pokemon (Agua, Tierra, Electrico, Fuego)
    private String descripcion;

    public Pokemon() {
    }

    public Pokemon(Integer id, String nombre, String tipoProducto, Double precio, String tipoPokemon, String descripcion) {
        this.id = id;
        this.nombre = nombre;
        this.tipoProducto = tipoProducto;
        this.precio = precio;
        this.tipoPokemon = tipoPokemon;
        this.descripcion = descripcion;
    }

    public static void setId(int id) {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public static void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipoProducto() {
        return tipoProducto;
    }

    public static void setTipoProducto(String tipoProducto) {
        this.tipoProducto = tipoProducto;
    }

    public Double getPrecio() {
        return precio;
    }

    public static void setPrecio(Double precio) {
        this.precio = precio;
    }

    public String getTipoPokemon() {
        return tipoPokemon;
    }

    public static void setTipoPokemon(String tipoPokemon) {
        this.tipoPokemon = tipoPokemon;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public static void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
}

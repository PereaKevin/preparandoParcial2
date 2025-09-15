package org.example;

import org.example.modelos.Cliente;
import org.example.modelos.Pokemon;
import org.example.modelos.Vendedor;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {

        //LA tienda pokemon tiene a disposision productos basados en la serie

        //Cada producto cuenta con los siguientes datos:
        //ID (entero)
        //Nombre (String)
        //Tipo (Peluche, Carta, Pokemon vivo)
        //Precio (Double)
        //Tipo (Agua, Tierra, Electrico, Fuego)
        //String Descripcion

        //construir una clase de tipo pokemon, que le cree a la clase modificadores de acceso privado, constructures, getter y setters y crear 2 objetos usandondo el contructor lleno
        Pokemon objeto = new Pokemon(1, "Picachu", "Carta", 30000.0, "Electrico", "Mejor amigo de Ahz");
        Pokemon objetoDos = new Pokemon(2, "Charmander", "Peluche", 160000.0, "Fuego", "");

        Cliente objetoCliente = new Cliente(1, "Pipe", LocalDate.of(2004-10-06), "Alemania", "Berlin", 4.0);
        Cliente objetoClienteDos = new Cliente();

        Vendedor objetoVendedor = new Vendedor(1, "Carlos", "12345678790", "CArlos@ahsdgsad.com", 14500000.0, 32);
        Vendedor objetoVendedorDos = new Vendedor();

        //cree un tercer objeto de tipo pokemon
        //crearelos con el constructor vacio

        Pokemon objetoTres = new Pokemon();
        objetoTres.setId(3);
        objetoTres.setNombre("Bulbasur");
        objetoTres.setTipoProducto("carta");
        objetoTres.setPrecio(145000.0);
        objetoTres.setTipoPokemon("agua");
        objetoTres.setDescripcion("asdsadas");

    }
}
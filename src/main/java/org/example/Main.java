package org.example;

import org.example.modelos.Cliente;
import org.example.modelos.Pokemon;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {

        Pokemon objeto = new Pokemon(1,"PICACHU","carta","electrico",30000.0,"mejor amigo de ash");
        Pokemon objetoDos = new Pokemon(2,"CHARMANDER","peluche","fuego",160000.0,"mejor pokemon de la historia");

        Cliente objetoCliente = new Cliente(1,"Pipe SAN", LocalDate.of(2004,10,6),"Alemania","Berlin",4.0);
        Cliente objetoClienteDos= new Cliente();

        //Necesito crear un 3 objeto de tipo POKEMON
        //crearlo con el constructor vacio
        //lenarlo a traves de los setters

        Pokemon objetoTres = new Pokemon();
        objetoTres.setId(1);
        objetoTres.setNombre("Ditto");
        objetoTres.setTipo("Vivo");
        objetoTres.setPrecio(3000.0);
        objetoTres.setTipoPokemon("Electrico");
        objetoTres.setDescripcion("Morado y lindo");



    }
}
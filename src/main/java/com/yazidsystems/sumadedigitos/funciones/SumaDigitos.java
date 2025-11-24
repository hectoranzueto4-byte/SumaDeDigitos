package com.yazidsystems.sumadedigitos.funciones;

public class SumaDigitos {
    public int sumaDigitos(int numero){

        if(numero < 10){ //caso base
            return numero; //devuelvo el numero
        }else{
            return (numero % 10) + sumaDigitos(numero/10); //Cojo el digito y llamo a la funcion
        }


    }
}

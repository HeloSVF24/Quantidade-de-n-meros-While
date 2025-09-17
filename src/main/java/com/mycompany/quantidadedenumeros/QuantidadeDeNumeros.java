/*Código onde é contado os números entre 100 e 125.
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.quantidadedenumeros;

/**
 *
 * @author Heloisa Silva 1 DS/AMS
 */

import java.util.Scanner;

public class QuantidadeDeNumeros {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Os limites já são fixos, mas deixei com Scanner para seguir sua instrução
        System.out.println("Contando quantos números existem entre 100 e 125...");

        //começa pelo 100
        int inicio = 100;
        //termina no 125
        int fim = 125;
        int contador = 0;

        int numero = inicio;

        while (numero <= fim) {
            contador++;
            numero++;
        }
        //o código contará também o número 100, sendo assim, em vez de ser 25, será 26 números
        System.out.println("Quantidade de números entre " + inicio + " e " + fim + ": " + contador);

        sc.close();
    }
}



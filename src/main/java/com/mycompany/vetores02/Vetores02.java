/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.vetores02;

import java.util.Scanner;

/**
 *
 * @author CARLOSDANIELCAMPOSSI
 */
public class Vetores02 {

    public static void main(String[] args) {
        
        //variaveis
        int l = 5;
        int c = 5;
        
        int[][] matriz = new int[l][c];
        Scanner abacate = new Scanner (System.in);
       
        
        //Sistema
        for (int i = 0; i < matriz.length; i ++) {
            for (int p = 0; p < matriz.length; p ++) {
                System.out.println("Digite os numeros na matriz " +"Linha " +  i + " Colula " + p);
                matriz[i][p] = abacate.nextInt ();
            }
        }
        
        for (int i = 0; i < matriz.length; i ++) {
            for (int p = 0; p < matriz.length; p ++) {
            }
        }
        System.out.println(matriz [0][0] + ", "+ matriz [0][1]+ ", " + matriz [0][2]+ ", " + matriz [0][3]+ ", " + matriz [0][4]+ ", ");
        System.out.println(matriz [1][0]+ ", " + matriz [1][1]+ ", " + matriz [1][2]+ ", " + matriz [1][3]+ ", " + matriz [1][4]+ ", ");
        System.out.println(matriz [2][0]+ ", " + matriz [2][1]+ ", " + matriz [2][2]+ ", " + matriz [2][3]+ ", " + matriz [2][4]+ ", ");
        System.out.println(matriz [3][0]+ ", " + matriz [3][1]+ ", " + matriz [3][2]+ ", " + matriz [3][3]+ ", " + matriz [3][4]+ ", ");
        System.out.println(matriz [4][0]+ ", " + matriz [4][1]+ ", " + matriz [4][2]+ ", " + matriz [4][3]+ ", " + matriz [4][4]+ ", ");
        
        
        
        
        
        
        
        
    }
}

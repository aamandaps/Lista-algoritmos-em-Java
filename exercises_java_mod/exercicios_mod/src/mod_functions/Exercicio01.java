package mod_functions;

import javax.swing.*;

/*Calcule e mostre o quadrado dos números entre 10 e 150.*/

public class Exercicio01 {

    public static void main (String[] args) {

        int num, quad=0; // Variável Local

        num = 10;

        while (num<=15)
        {
            quad = CalcQuadrado(num); // o retorno vai ficar armazenado no quad
            JOptionPane.showMessageDialog(null, "Quadrado de "+num+" = "+quad);

            num += 1;
        }
    } // Fim Main

    // Função do Cálculo
    static int CalcQuadrado(int n) {

        return (n*n);
    } // Fim Função
}

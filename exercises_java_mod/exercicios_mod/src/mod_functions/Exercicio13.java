package mod_functions;

import javax.swing.JOptionPane;

/*Calcule e mostre quantos anos serão necessários para que Ana seja maior que Maria,
  sabendo que Ana tem 1,10 m e cresce 3 cm ao ano e Maria tem 1,5 m e cresce 2 cm ao ano.*/

public class Exercicio13 {

    public static void main (String[] args) {

        Double ana = 1.10, maria = 1.50;
        int anos=0;

        anos = CalcAnos(ana,maria,anos); // anos vai armazenar o retorno

        JOptionPane.showMessageDialog(null, "Vai levar "+anos+" anos para que Ana seja maior que Maria.");
    } // Fim Main

    // Função
    static int CalcAnos(Double ana, Double maria, int anos) {

        // Loop que quantos anos serão necessários
        do
        {
            ana += (0.03);
            maria += (0.02);

            anos += 1;
        }
        while (ana<=maria);

        return anos;

    } // Fim Função

}


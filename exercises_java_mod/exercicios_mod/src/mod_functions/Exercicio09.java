// Deu overflow :/

package mod_functions;

import javax.swing.JOptionPane;

/*Calcule a quantidade de grãos contidos em um tabuleiro de xadrez, os grãos dobram a cada casa.*/

public class Exercicio09 {

    public static void main (String[] args) {

        int grao=1, casa=1, soma;

        soma = QntGrao(grao, casa);

        JOptionPane.showMessageDialog(null, "Total de grãos = "+soma);
    } // Fim Main

    static int QntGrao(int grao, int casa) {
        int total=0;

        while (casa<=64)
        {
            grao *=2;
            total += grao;
            casa+=1;
        }

        return total;
    }
}

package mod_functions;

import javax.swing.JOptionPane;

/* Receba um número inteiro. Calcule e mostre o seu fatorial. */

public class Exercicio02 {

    public static void main (String[] args) {

        int num, cont, fat=1;

        num = Integer.parseInt(JOptionPane.showInputDialog("Digite um número: "));

        // Loop Fatorial
        for (cont=num; cont>1; cont--)
        {
            fat = CalcFatorial(fat, cont); // Armazena o retorno
        }

        JOptionPane.showMessageDialog(null, "O fatorial de "+num+" é "+fat);
    }

    static int CalcFatorial(int fat, int cont) {

        return fat*cont;
    }

}

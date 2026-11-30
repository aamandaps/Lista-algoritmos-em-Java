package mod_procedures;

import javax.swing.*;

/* Receba um valor inteiro. Verifique e mostre se é divisível por 2 e 3. */

public class Exercicio07 {

    static int num;

    public static void main (String[] args) {

        num = Integer.parseInt(JOptionPane.showInputDialog("Digite um número: "));

        Divisao();
    } // Fim Main

    static void Divisao() {

        if (num%2==0 && num%3==0)
        {
            JOptionPane.showMessageDialog(null, "Esse número é divisível por 2 e por 3.");
        }
        else
        {
            JOptionPane.showMessageDialog(null, "Esse número não é divisível por 2 e por 3.");
        } // Fim Procedimento
    }
}


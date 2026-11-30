package mod_procedures;

import javax.swing.*;

/*Receba 2 números inteiros. Verifique e mostre se o maior número é múltiplo do menor*/

public class Exercicio09 {

    static int n1, n2;

    public static void main (String[] args) {

        n1 = Integer.parseInt(JOptionPane.showInputDialog("Insira um valor: "));
        n2 = Integer.parseInt(JOptionPane.showInputDialog("Insira um outro valor: "));

        Multiplo();
    } // Fim Main

    static void Multiplo() {

        if (n1>n2 && n1%n2==0)
        {
            JOptionPane.showMessageDialog(null, "O maior ("+n1+"), é múltiplo do menor ("+n2+").");
        }
        else if (n2>n1 && n2%n1==0)
        {
            JOptionPane.showMessageDialog(null, "O maior ("+n2+"), é múltiplo do menor ("+n1+").");
        }
    }

}

package mod_procedures;

import javax.swing.*;

/*Receba 3 valores obrigatoriamente em ordem crescente e um 4o valor não necessariamente em ordem.
     Mostre os 4 números em ordem crescente.*/

public class Exercicio06 {

    static int v1, v2, v3, v4;

    public static void main (String[] args) {

        v1 = Integer.parseInt(JOptionPane.showInputDialog("Digite um valor: "));
        v2 = Integer.parseInt(JOptionPane.showInputDialog("Digite um valor maior que o anterior: "));
        v3 = Integer.parseInt(JOptionPane.showInputDialog("Digite um valor maior que o anterior: "));
        v4 = Integer.parseInt(JOptionPane.showInputDialog("Digite um valor aleatório: "));

        // Validando valores
        if (v1>v2 || v3<v2)
        {
            JOptionPane.showMessageDialog(null, "O três primeiros devem estar em ordem crescente !!");
            return;
        }

        OrdemCresc();
    }// Fim Main

    static void OrdemCresc() {

        if (v4<v1)
        {
            JOptionPane.showMessageDialog(null, "A ordem é: "+v4+", "+v1+", "+v2+", "+v3);
        }
        else if (v4>v1 && v4<v2)
        {
            JOptionPane.showMessageDialog(null, "A ordem é: "+v1+", "+v4+", "+v2+", "+v3);
        }
        else if (v4>v2 && v4<v3)
        {
            JOptionPane.showMessageDialog(null, "A ordem é: "+v1+", "+v2+", "+v4+", "+v3);
        }
        else
        {
            JOptionPane.showMessageDialog(null, "A ordem é: "+v1+", "+v2+", "+v3+", "+v4);
        } // Fim Procedimento
    }
}

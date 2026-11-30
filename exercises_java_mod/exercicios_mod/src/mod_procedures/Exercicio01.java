package mod_procedures;

import javax.swing.*;

/*Receba 2 valores inteiros. Calcule e mostre a diferença entre eles.*/

public class Exercicio01 {

    static int n1, n2, dif; // Variáveis globais

    public static void main (String[] args) {

        n1 = Integer.parseInt(JOptionPane.showInputDialog("Digite um número: "));
        n2 = Integer.parseInt(JOptionPane.showInputDialog("Digite um número: "));

        ProcedureDif();

        JOptionPane.showMessageDialog(null, "A diferença é igual à: "+dif);
    } // Fim Main

    // Procedimento
    static void ProcedureDif() {

        if (n1>n2)
        {
            dif = (n1-n2);
        }
        else
        {
            dif = (n2-n1);
        }
    } // Fim Procedimento
}

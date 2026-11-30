package mod_procedures;

import javax.swing.*;

/*Receba 2 valores reais. Calcule e mostre o maior deles.*/

public class Exercicio02 {

    static Double v1, v2, maior; // Variáveis globais

    public static void main (String[] args) {

        v1 = Double.parseDouble(JOptionPane.showInputDialog("Digite um valor real: "));
        v2 = Double.parseDouble(JOptionPane.showInputDialog("Digite um número real: "));

        MaiorValor();

        JOptionPane.showMessageDialog(null, "O maior valor é "+maior);
    }// Fim Main

    static void MaiorValor() {

        if (v1>v2)
        {
            maior = v1;
        }
        else
        {
            maior = v2;
        }
    }
}

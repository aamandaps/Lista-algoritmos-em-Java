package mod_procedures;

import javax.swing.*;

/*Receba 2 valores inteiros e diferentes. Mostre seus valores em ordem crescente.*/

public class Exercicio05 {

    static int v1, v2, maior, menor;

    public static void main (String[] args) {

        v1 = Integer.parseInt(JOptionPane.showInputDialog("Digite o primeiro valor: "));
        v2 = Integer.parseInt(JOptionPane.showInputDialog("Digite o segundo valor: "));

        OrdemCresc();
        JOptionPane.showMessageDialog(null, "A ordem é: "+maior+","+menor);
    }

    static void OrdemCresc() {

        if (v1>v2)
        {
            maior = v1;
            menor = v2;
        }
        else
        {
            maior = v2;
            menor = v1;
        } // Fim Procedimento
    }
}

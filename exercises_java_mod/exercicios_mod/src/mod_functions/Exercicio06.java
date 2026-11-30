package mod_functions;

import javax.swing.JOptionPane;

/*Receba um número N. Calcule e mostre a série 1 + 1/1! + 1/2! + ... + 1/N!*/

public class Exercicio06 {

    public static void main (String[] args) {

        int num;
        double soma=1.0;

        num = Integer.parseInt(JOptionPane.showInputDialog("Insira um número: "));

        JOptionPane.showMessageDialog(null, "Soma = "+
                String.format("%.2f", CalcTermo(num,soma))); // Recebe o retorno da Função Soma
    } // Fim Main

    static double CalcTermo(int n, double soma) {
        int i;

        // Loop até num
        for (i=1; i<n+1; i++)
        {

            soma += (1.0/CalcFat(i)); // Recebe o retorno da Função Fatorial

        }

        return soma;
    } // Fim Função Soma

    static int CalcFat(int i) {

        int j, fat=1;

        // Loop do Fatorial
        for (j=1; j<=i; j++)
        {
            fat *= j;

        }

        return fat;
    } // Fim Função Fatorial
}



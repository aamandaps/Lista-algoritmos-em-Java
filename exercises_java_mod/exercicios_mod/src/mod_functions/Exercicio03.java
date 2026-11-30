package mod_functions;

import javax.swing.JOptionPane;

/*Receba um número. Calcule e mostre a série 1 + 1/2 + 1/3 + ... + 1/N.*/

public class Exercicio03 {

    public static void main (String[] args) {

        int num, cont=1;
        double soma=0.0;

        num = Integer.parseInt(JOptionPane.showInputDialog("Digite um número: "));

        // Retorna da Função
        JOptionPane.showMessageDialog(null, "A soma é igual à " +
                String.format("%.2f", CalcSerie(num, cont, soma)));

    }

    // Função que vai retornar um double
    static double CalcSerie(int n,int i, double soma) {

        while (i<n+1)
        {
            soma = (soma + 1.0/i);

            i += 1;
        }

        return soma;
    }
}

// TA ERRADO ESSA MERDA

package mod_functions;

import javax.swing.JOptionPane;

/*Receba um número inteiro.
  Calcule e mostre a série de Fibonacci até o seu N’nésimo termo.*/

public class Exercicio07 {

    public static void main (String[] args) {

        int n, i=0, prim=0;

        n = Integer.parseInt(JOptionPane.showInputDialog("Digite um número: "));

        while (i<n)
        {
            System.out.println(CalcFibonacci(prim));

            i += 1;
        }

    } // Fim Main

    static int CalcFibonacci(int prim) {
        int seg =1, prox;

        prox = prim + seg;

        // Atualizando a sequência
        prim = seg;
        seg = prox;

        return seg;
    } // Fim Função

}

package mod_functions;

import javax.swing.JOptionPane;
import java.awt.*;

/*Receba 100 números inteiros reais. Verifique e mostre o maior e o menor valor.
Obs. somente valores positivos.*/

public class Exercicio08 {

    public static void main (String[] args) {

        int num, maior, menor, cont=1;

        num = Integer.parseInt(JOptionPane.showInputDialog("Digite um valor: "));

        // Validação
        if (num<0)
        {
            JOptionPane.showMessageDialog(null, "Somente valores positivos !!");

            num = Integer.parseInt(JOptionPane.showInputDialog("Digite um valor: "));
        }

        maior = num;
        menor = num;

        while (cont<10)
        {
            num = Integer.parseInt(JOptionPane.showInputDialog("Digite um valor: "));

            // Validação
            if (num<0)
            {
                JOptionPane.showMessageDialog(null, "Somente valores positivos !!");

                num = Integer.parseInt(JOptionPane.showInputDialog("Digite um valor: "));
            }

            maior = CompMaior(num,maior);
            menor = CompMenor(num,menor);

            cont+=1;
        }

        JOptionPane.showMessageDialog(null, "O maior número é igual à "+maior+", e o menor número é igual à "+menor);
    } // Fim Main

    // Função Maior Valor
    static int CompMaior(int n, int maior) {

        if (n>maior)
        {
            maior = n;
        }

        return maior;
    } // Fim Função

    // Função Menor Valor
    static int CompMenor(int n, int menor) {

        if (n<menor)
        {
            menor = n;
        }

        return menor;
    } // Fim Função

}



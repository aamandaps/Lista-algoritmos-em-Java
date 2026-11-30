package mod_functions;

import javax.swing.JOptionPane;

/*Receba 2 números inteiros, verifique qual o maior entre eles.
 Calcule e mostre o resultado da somatória dos números ímpares entre esses valores. */

public class Exercicio05 {

    static int maior, menor; // Globais
    public static void main (String[] args) {

        int n1, n2, soma=0; // Locais

        n1 = Integer.parseInt(JOptionPane.showInputDialog("Digite um número: "));
        n2 = Integer.parseInt(JOptionPane.showInputDialog("Digite um número: "));

        Verif(n1,n2); // Chamando procedimento
        JOptionPane.showMessageDialog(null,
                                "A soma dos números ímpares que há entre esses dois valores é: "
                                        +CalcSoma(maior,menor,soma));
    } // Fim Main

    // Procedimento que verifica maior e menor
    static void Verif(int n1, int n2) {

        if (n1>n2)
        {
            maior = n1;
            menor = n2;
        }
        else
        {
            maior = n2;
            menor = n1;
        }
    } // Fim Procedimento

    // Função
    static int CalcSoma(int maior, int menor, int soma) {

        // Loop do menor até o maior valor
        for (int cont=menor; menor<maior; menor++)
        {
            // Verificando se é ímpar
            if (cont%2 != 0)
            {
                soma += cont;
            }
        }

        return soma;

    } // Fim Função
}

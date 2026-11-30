package mod_functions;

import javax.swing.JOptionPane;

/*Calcule e mostre a série 1 + 2/3 + 3/5 + ... + 50/99*/

public class Exercicio12 {

    public static void main (String[] args) {

        int num =1, den=1;
        Double soma=0.0;

        soma = CalcTermo(num, den);

        JOptionPane.showMessageDialog(null, "Soma = "+String.format("%.2f",soma ));
    } // Fim Main

    static Double CalcTermo(int num, int den) {

        double soma = 0.0;

        do
        {
            soma += (double)num/den;
            num +=1;
            den +=2;
        }
        while (num<=50);

        return soma;
    } // Fim Função
}

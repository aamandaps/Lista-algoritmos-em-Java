package mod_functions;

import javax.swing.JOptionPane;

/*Calcule e mostre a série 1 – 2/4 + 3/9 – 4/16 + 5/25 - ... + 15/225*/

public class Exercicio15 {

    public static void main (String[] args) {

        int num=1, den=1;
        double soma;

        soma = CalcSerie(num, den);
        JOptionPane.showMessageDialog(null, "Soma = "+String.format("%.2f", soma));
    } // Fim Main

    static double CalcSerie (int num, int den) {

        double res=0.0, termo=0.0;


        do
        {
            den = num*num;
            termo += (double) num/den;

            // Verificando prox operação da série
            if (num%2==0)
            {
                res -= termo;
            }
            else
            {
                res += termo;
            }

            num +=1;
        }
        while (num<=15);

        return res;
    } // Fim Função
}

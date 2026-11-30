package mod_functions;

import javax.swing.JOptionPane;

/*Mostre todas as possibilidades de 2 dados de forma que a soma tenha como resultado 7.*/

public class Exercicio11 {

    public static void main (String[] args) {

        int d1, d2=1;

        // Loop que percorre D1 (loop que vai armazenar o retorno)
        for(d1=1; d1<=6; d1++)
        {
            JOptionPane.showMessageDialog(null, CalcCombinacao(d1, d2));
        }
    } // Fim Main

    // Função que vai retornar uma string
    static String CalcCombinacao(int d1, int d2) {

        int soma;
        String comb="";

        // Loop que percorre D2
        for (d2=1; d2<=6; d2++)
        {
            soma = d1+d2;
            if (soma==7)
            {
                comb = "A combinação "+d1+" + "+d2+" resulta em 7";

            }
        }
        return comb;
    } // Fim Função
}

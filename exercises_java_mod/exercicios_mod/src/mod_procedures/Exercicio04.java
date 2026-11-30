package mod_procedures;

import javax.swing.*;

/*Receba 4 notas bimestrais de um aluno. Calcule e mostre a média aritmética.
     Mostre a mensagem de acordo com a média*/

public class Exercicio04 {

    static int n1, n2, n3, n4;
    static Double media;

    public static void main (String[] args) {

        n1 = Integer.parseInt(JOptionPane.showInputDialog("Insira a primeira nota: "));
        n2 = Integer.parseInt(JOptionPane.showInputDialog("Insira a segunda nota: "));
        n3 = Integer.parseInt(JOptionPane.showInputDialog("Insira a terceira nota: "));
        n4 = Integer.parseInt(JOptionPane.showInputDialog("Insira a quarta nota: "));


        CalculoMedia();
        JOptionPane.showMessageDialog(null, "Média = "+String.format("%.2f",media));

        Resultado();
    }// Fim Main

    static void CalculoMedia() {

        media = (n1+n2+n3+n4)/4.0;
    }// Fim Procedimento

    static void Resultado() {

        if (media<3.0)
        {
            JOptionPane.showMessageDialog(null,"Aluno Reprovado");
        }
        else if (media>6.0)
        {
            JOptionPane.showMessageDialog(null, "Aluno Aprovado");
        }
        else
        {
            JOptionPane.showMessageDialog(null,"Aluno em Exame");
        }
    } // Fim Procedimento
}

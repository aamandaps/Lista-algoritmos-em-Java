package mod_procedures;

import javax.swing.*;

/*Receba o número de voltas, a extensão do circuito (em metros) e o tempo de duração (minutos).
Calcule e mostre a velocidade média em km/h.*/

public class Exercicio10 {

    static int num_v;
    static Double metros, tempo, vel;

    public static void main (String[] args) {

        num_v = Integer.parseInt(JOptionPane.showInputDialog("Insira o número de voltas: "));
        metros = Double.parseDouble(JOptionPane.showInputDialog("Insira quantos metros foram percorridos: "));
        tempo = Double.parseDouble(JOptionPane.showInputDialog("Insira a duração do percurso (em minutos): "));

        Calculo();
        JOptionPane.showMessageDialog(null, "Velocidade média = "+String.format("%.2f", vel)+"km/h");
    }

    static void Calculo() {

        if (num_v>1)
        {
            metros *= num_v;
            metros /= 1000;
            tempo /= 60;
            vel = metros/tempo;
        }
        else if (num_v == 1)
        {
            metros /= 1000;
            tempo /= 60;
            vel = metros/tempo;
        }
        else
        {
            JOptionPane.showMessageDialog(null, "Insira um número de voltas maior ou igual à 1. ");
        }
    } // Fim Procedimento
}

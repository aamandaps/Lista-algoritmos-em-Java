package mod_procedures;

import javax.swing.*;

/*Receba a hora de início e de final de um jogo (HH,MM), calcular o tempo do jogo em
horas e minutos, sabendo que o tempo máximo é menor que 24 horas e pode começar num dia e terminar noutro.*/

public class Exercicio08 {

    static int hora_i, min_i, hora_f, min_f, qnt_hora, qnt_min;

    public static void main(String[] args) {

        hora_i = Integer.parseInt(JOptionPane.showInputDialog("Digite a hora que você começou a jogar: "));
        min_i = Integer.parseInt(JOptionPane.showInputDialog("Digite o minuto que você começou a jogar: "));
        hora_f = Integer.parseInt(JOptionPane.showInputDialog("Digite a hora que você parou de jogar: "));
        min_f = Integer.parseInt(JOptionPane.showInputDialog("Digite o minuto que você parou de jogar: "));

        Verificacao();
        Calculo();

        JOptionPane.showMessageDialog(null, "Você jogou por "+qnt_hora+"hr e "+qnt_min+"min");
    } // Fim Main

    static void Verificacao() {

        // Verificando horas
        if (hora_i>hora_f)
        {
            hora_f += 24;
        }
        // Verificando minutos
        else if (min_f<min_i)
        {
            min_f += 60;
            hora_f -= 1;
        }
    } // Fim Procedimento

    static void Calculo() {

        qnt_hora = hora_f - hora_i;
        qnt_min = min_f - min_i;
    } // Fim Procedimento

}

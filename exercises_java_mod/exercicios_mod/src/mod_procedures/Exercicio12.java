package mod_procedures;

import javax.swing.*;

/*Receba o tipo de investimento (1 = poupança e 2 = renda fixa) e o valor do investimento.
Calcule e mostre o valor corrigido em 30 dias sabendo que a poupança = 3% e a renda fixa = 5%.
Demais tipos não serão considerados. */

public class Exercicio12 {

    static String tipo, poup="poupança", rend_fixa="renda fixa";
    static Double rend, valor;

    public static void main (String[] args) {

        tipo = JOptionPane.showInputDialog("Digite qual o tipo de investimento: ");
        valor = Double.parseDouble(JOptionPane.showInputDialog("Digite o valor investido: "));

        CalcRend();
        JOptionPane.showMessageDialog(null, "Rendimento = R$"+String.format("%.2f",rend));
    } // Fim Main

    static void CalcRend() {

        if (tipo.equals(poup))
        {
            rend = (valor*1.03);
        }
        else if (tipo.equals(rend_fixa))
        {
            rend = (valor*1.05);
        }
        else
        {
            JOptionPane.showMessageDialog(null, "Insira um investimento válido.");
        }
    }// Fim Procedimento

}

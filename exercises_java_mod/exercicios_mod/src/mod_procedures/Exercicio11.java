package mod_procedures;

import javax.swing.*;

/*Receba o preço atual e a média mensal de um produto. Calcule e mostre o novo preço*/

public class Exercicio11 {

    static Double media_mensal, preco_atual, preco_novo;

    public static void main (String[] args) {

        preco_atual = Double.parseDouble(JOptionPane.showInputDialog("Insira o preço atual do produto: "));
        media_mensal = Double.parseDouble(JOptionPane.showInputDialog("Insira a média mensal do produto: "));

        CalculoPreco();
        JOptionPane.showMessageDialog(null, "O novo preço é: R$" +
                String.format("%.2f", preco_novo));
    } // Fim Main

    static void CalculoPreco() {

        // Cálculo +10%
        if (preco_atual<30.00 && media_mensal<500)
        {
            preco_novo = (preco_atual*1.10);
        }
        // Cálculo +15%
        else if (preco_atual>=30.00 && preco_atual<80.00 && media_mensal>=500 && media_mensal<1000)
        {
            preco_novo = (preco_atual*1.15);
        }
        // Cálculo -5%
        else if (preco_atual>=80.00 && media_mensal>=1000)
        {
            preco_novo = (preco_atual*(1-0.5));
        }
        else
        {
            JOptionPane.showMessageDialog(null, "O preço permanece o mesmo.");
        }
    } // Fim Procedimento
}

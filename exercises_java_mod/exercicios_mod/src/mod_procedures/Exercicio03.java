package mod_procedures;

import javax.swing.*;

/*Receba 3 coeficientes A, B, e C de uma equação do 2o grau da fórmula AX2+BX+C=0.
Verifique e mostre a existência de raízes reais e se caso exista, calcule e mostre.*/

public class Exercicio03 {

    // Globais
    static int A, B, C;
    static Double Delta, X1, X2;

    public static void main (String[] args) {

        A = Integer.parseInt(JOptionPane.showInputDialog("Insira o valor de A: "));

        // Validando A
        if (A==0)
        {
            JOptionPane.showMessageDialog(null, "O valor de A não pode ser igual à zero !!");

            A = Integer.parseInt(JOptionPane.showInputDialog("Insira o valor de A: "));
        }

        B = Integer.parseInt(JOptionPane.showInputDialog("Insira o valor de B: "));
        C = Integer.parseInt(JOptionPane.showInputDialog("Insira o valor de C: "));

        CalculoDelta();
        RaizesDelta();
    }

    // Procedimento
    static void CalculoDelta() {

        Delta = (Math.pow(B,2) - (4*A*C));
    }

    // Procedimento
    static void RaizesDelta() {

        if (Delta<0)
        {
            JOptionPane.showMessageDialog(null, "Delta = "+String.format("%.2f", Delta)+"\nNão há raízes");
        } else if (Delta==0)
        {
            X1 = (double)(-B/(2*A));

            JOptionPane.showMessageDialog(null, "Delta = "+String.format("%.2f", Delta)+
                                            "\n Há apenas uma raíz.\nX = "+String.format("%.2f",X1));
        }
        else
        {
            X1 = (-B + Math.sqrt(Delta))/(2*A);
            X2 = (-B - Math.sqrt(Delta)) /(2*A);

            JOptionPane.showMessageDialog(null, "Delta = "+String.format("%.2f",Delta)+
                    "\nHá duas raízes.\nX1 = "+String.format("%.2f",X1)+"\nX2 = "+String.format("%.2f",X2));
        }
    }
}

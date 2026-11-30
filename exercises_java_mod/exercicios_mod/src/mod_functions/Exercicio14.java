package mod_functions;

import javax.swing.JOptionPane;

/*Receba o número da base e do expoente. Calcule e mostre o valor da potência.*/

public class Exercicio14 {

    public static void main (String[] args) {

        int exp, base, pot;

        base  = Integer.parseInt(JOptionPane.showInputDialog("Digite a base: "));
        exp = Integer.parseInt(JOptionPane.showInputDialog("Digite o expoente: "));

        pot = CalcPot(base,exp);

        JOptionPane.showMessageDialog(null, "O resultado da potência é: "+pot);
    } // Fim Main

    static int CalcPot(int base, int expoente) {

        int i, res=1;

        for (i=1; i<=expoente; i++)
        {
            res *= base;
        }

        return res;
    }
}

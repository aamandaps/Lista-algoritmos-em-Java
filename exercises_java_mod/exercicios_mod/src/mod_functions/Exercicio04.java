package mod_functions;

import javax.swing.JOptionPane;

/*Receba um número. Calcule e mostre os resultados da tabuada desse número.*/

public class Exercicio04 {

    public static void main (String[] args) {

        int num, cont=0;

        num = Integer.parseInt(JOptionPane.showInputDialog("Insira um número: "));

        while (cont<=10)
        {
            // Retorno
            JOptionPane.showMessageDialog(null, num+"x"+cont+"="+
                    CalcTabuada(cont, num));

            cont += 1;
        }
    }

    // Função
    static int CalcTabuada(int i, int n) {

        return i*n;
    }
}

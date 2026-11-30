package mod_functions;

import javax.swing.JOptionPane;

/*Receba 2 números inteiros.Verifique e mostre todos os números primos existentes entre eles*/

public class Exercicio10 {

    public static void main (String[] args) {

        int n1, n2, maior, menor;

        n1 = Integer.parseInt(JOptionPane.showInputDialog("Digite um número: "));
        n2 = Integer.parseInt(JOptionPane.showInputDialog("Digite um número: "));

        if (n1>n2)
        {
            maior=n1;
            menor=n2;
        }
        else
        {
            maior=n2;
            menor=n1;
        }

        // Loop que vai percorrer os números
        for (int num=menor; num<maior; num++)
        {
            int resultado;
            resultado = CalcPrimos(num);

            // Tratamento do retorno para mostra APENAS números primos
            if (resultado != -1)
            {
                JOptionPane.showMessageDialog(null, "Número primo ->"+resultado);
            }
        }


    } // Fim Main

    // Função
    static int CalcPrimos(int n) {

        int divisor, qnt_div=0;

        // Loop que vai percorrer os divisores
        for(divisor=1; divisor<=n; divisor++)
        {
            if (n%divisor==0)
            {
                qnt_div +=1;
            }
        }

        // Se o número não for primo, o retorno vai ser inválido
        if (qnt_div==2)
        {
            return n;
        }
        else
        {
            return -1;
        }
    } // Fim Função
}

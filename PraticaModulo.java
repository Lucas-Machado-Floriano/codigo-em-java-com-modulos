package ModulosCodigos;

import javax.swing.JOptionPane;

public class PraticaModulo {
    public static void main(String[] args) {
        int opcao;

        do {
            // Menu de opções
            String menu = "Escolha uma opção:\n"
                        + "1 - Realizar operação\n"
                        + "2 - Sair";
            opcao = Integer.parseInt(JOptionPane.showInputDialog(null, menu));

            switch (opcao) {
                case 1:
                    int n1 = Integer.parseInt(JOptionPane.showInputDialog(null, "Digite o primeiro número"));
                    int n2 = Integer.parseInt(JOptionPane.showInputDialog(null, "Digite o segundo número"));
                    char op = JOptionPane.showInputDialog("Operação (+, -, * ou /)").charAt(0);
                    JOptionPane.showMessageDialog(null, "Resultado: " + operacao(n1, n2, op));
                    break;

                case 2:
                    JOptionPane.showMessageDialog(null, "Saindo do programa...");
                    break;

                default:
                    JOptionPane.showMessageDialog(null, "Opção inválida!");
                    break;
            }

        } while (opcao != 2);
    }

    public static Number operacao(int n1, int n2, char op) {
        switch (op) {
            case '+':
                return somar(n1, n2);
            case '-':
                return diminuir(n1, n2);
            case '*':
                return multiplicar(n1, n2);
            case '/':
                return dividir(n1, n2);
            default:
                JOptionPane.showMessageDialog(null, "Operação inválida!");
                return 0;
        }
    }

    public static int somar(int n1, int n2) {
        return n1 + n2;
    }

    public static int diminuir(int n1, int n2) {
        return n1 - n2;
    }

    public static int multiplicar(int n1, int n2) {
        return n1 * n2;
    }

    public static double dividir(int n1, int n2) {
        if (n2 == 0) {
            JOptionPane.showMessageDialog(null, "Erro: divisão por zero!");
            return 0;
        } else {
            return (double) n1 / n2;
        }
    }
}

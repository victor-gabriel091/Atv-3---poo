package Questao05;

import javax.swing.JOptionPane;

public class CalculadoraSimples {
    public static void main(String[] args) {
        try {
            String input1 = JOptionPane.showInputDialog("Digite o primeiro número:");
            String input2 = JOptionPane.showInputDialog("Digite o segundo número:");

            double num1 = Double.parseDouble(input1);
            double num2 = Double.parseDouble(input2);

            Object[] opcoes = {"+", "-", "×", "÷"};
            int escolha = JOptionPane.showOptionDialog(
                    null,
                    "Escolha a operação desejada:",
                    "Calculadora Simples",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    opcoes,
                    opcoes[0]
            );

            double resultado = 0;
            String operacao = "";

            switch (escolha) {
                case 0: 
                    resultado = num1 + num2;
                    operacao = "+";
                    break;
                case 1: 
                    resultado = num1 - num2;
                    operacao = "-";
                    break;
                case 2: 
                    resultado = num1 * num2;
                    operacao = "×";
                    break;
                case 3: 
                    if (num2 == 0) {
                        JOptionPane.showMessageDialog(null, "Erro: divisão por zero não é permitida!");
                        return;
                    }
                    resultado = num1 / num2;
                    operacao = "÷";
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Nenhuma operação selecionada.");
                    return;
            }

            JOptionPane.showMessageDialog(null,
                    "Resultado: " + num1 + " " + operacao + " " + num2 + " = " + resultado);

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Erro: insira apenas números válidos!");
        }
    }
}


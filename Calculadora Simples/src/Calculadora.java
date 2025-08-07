import javax.swing.*;
import java.awt.event.ActionListener;

public class Calculadora {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Calculadora Simples");
        frame.setSize(400,250);

    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setLayout(null);

    JTextField campo1 = new JTextField();
    campo1.setBounds(50,30,120,30);
    frame.add(campo1);

    JTextField campo2 = new JTextField();
    campo2.setBounds(220,30,120,30);
    frame.add(campo2);

    JLabel resultadoLabel = new JLabel("Resultado: ");
    resultadoLabel.setBounds(50,80,300,30);
    frame.add(resultadoLabel);

    //botoes
    JButton botaoSoma = new JButton("+");
    botaoSoma.setBounds(50,130,60,30);
    frame.add(botaoSoma);

    JButton botaoSub = new JButton("-");
    botaoSub.setBounds(120,130,60,30);
    frame.add(botaoSub);

        JButton botaoMul = new JButton("*");
        botaoMul.setBounds(190,130,60,30);
        frame.add(botaoMul);

        JButton botaoDiv = new JButton("/");
        botaoDiv.setBounds(260,130,60,30);
        frame.add(botaoDiv);


        ActionListener acao = e ->{
            try{
                double num1 = Double.parseDouble(campo1.getText());
                double num2 = Double.parseDouble(campo2.getText());
                double resultado = 0;

                if (e.getSource() == botaoSoma) {
                    resultado = num1 + num2;
                } else if (e.getSource() == botaoSub) {
                    resultado = num1 - num2;
                } else if (e.getSource() == botaoMul) {
                    resultado = num1 * num2;
                } else if (e.getSource() == botaoDiv) {
                    if (num2 == 0) {
                        resultadoLabel.setText("Erro: divisão por zero");
                        return;
                    }
                    resultado = num1 / num2;
                }

                resultadoLabel.setText("Resultado: " + resultado);
            } catch (NumberFormatException ex) {
                resultadoLabel.setText("Erro: digite números válidos");
            }
        };

        // Ligando os botões às ações
        botaoSoma.addActionListener(acao);
        botaoSub.addActionListener(acao);
        botaoMul.addActionListener(acao);
        botaoDiv.addActionListener(acao);

        // Exibir a janela
        frame.setVisible(true);
    }
}
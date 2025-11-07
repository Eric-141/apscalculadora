import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class  Apscalculadora extends JFrame {
    private JTextField campoValor1;
    private JTextField campoValor2;
    private JComboBox<String> operacaoBox;
    private JLabel resultadoLabel;

    public Apscalculadora() {
        setTitle(" Calculadora Simples");
        setSize(300, 250);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null); 
        setLayout(new GridLayout(6, 1, 10, 5));

        // Componentes
        campoValor1 = new JTextField();
        campoValor2 = new JTextField();
        operacaoBox = new JComboBox<>(new String[]{"+", "-", "*", "/"});
        JButton botaoCalcular = new JButton("Calcular");
        resultadoLabel = new JLabel("Resultado: ", JLabel.CENTER);

       
        add(new JLabel("Digite o primeiro valor:"));
        add(campoValor1);

        add(new JLabel("Digite o segundo valor:"));
        add(campoValor2);

        add(new JLabel("Escolha a operação:"));
        add(operacaoBox);

        add(botaoCalcular);
        add(resultadoLabel);

        
        botaoCalcular.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                calcular();
            }
        });

        setVisible(true);
    }

    private void calcular() {
        try {
            double valor1 = Double.parseDouble(campoValor1.getText());
            double valor2 = Double.parseDouble(campoValor2.getText());
            String operacao = (String) operacaoBox.getSelectedItem();
            double resultado = realizarCalculo(valor1, valor2, operacao);
            resultadoLabel.setText("Resultado: " + resultado);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Digite apenas números válidos.", "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private double realizarCalculo(double valor1, double valor2, String operacao) {
        switch (operacao) {
            case "+":
                return valor1 + valor2;
            case "-":
                return valor1 - valor2;
            case "*":
                return valor1 * valor2;
            case "/":
                if (valor2 == 0) {
                    JOptionPane.showMessageDialog(this, "Erro: divisão por zero.", "Erro", JOptionPane.ERROR_MESSAGE);
                    return 0;
                }
                return valor1 / valor2;
            default:
                JOptionPane.showMessageDialog(this, "Operação inválida.", "Erro", JOptionPane.ERROR_MESSAGE);
                return 0;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Apscalculadora());
    }
}

   
    


    
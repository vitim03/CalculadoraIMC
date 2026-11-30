
import javax.swing.*;
import java.awt.*;

public class TelaIMC extends JFrame {

    private JTextField txtPeso;
    private JTextField txtAltura;
    private JLabel lblResultado;

    public TelaIMC() {

        setTitle("Calculadora de IMC");
        setSize(700, 420);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel painel = new JPanel(new GridLayout(4, 2, 15, 20));
        painel.setBorder(BorderFactory.createEmptyBorder(35, 35, 35, 35));
        painel.setBackground(new Color(245, 245, 245));

        JLabel lblPeso = new JLabel("Peso (kg):");
        lblPeso.setFont(new Font("Arial", Font.PLAIN, 25));

        txtPeso = new JTextField();
        txtPeso.setFont(new Font("Arial", Font.PLAIN, 24));

        JLabel lblAltura = new JLabel("Altura (m):");
        lblAltura.setFont(new Font("Arial", Font.PLAIN, 25));

        txtAltura = new JTextField();
        txtAltura.setFont(new Font("Arial", Font.PLAIN, 24));

        JButton btnCalcular = new JButton("Calcular IMC");
        btnCalcular.setFont(new Font("Arial", Font.PLAIN, 22));

        JButton btnLimpar = new JButton("Limpar");
        btnLimpar.setFont(new Font("Arial", Font.PLAIN, 22));

        lblResultado = new JLabel("Resultado aparecerá aqui");
        lblResultado.setFont(new Font("Arial", Font.BOLD, 22));
        lblResultado.setHorizontalAlignment(SwingConstants.CENTER);

        painel.add(lblPeso);
        painel.add(txtPeso);

        painel.add(lblAltura);
        painel.add(txtAltura);

        painel.add(btnCalcular);
        painel.add(btnLimpar);

        painel.add(new JLabel(""));
        painel.add(lblResultado);

        add(painel);

        btnCalcular.addActionListener(e -> calcularIMC());

        btnLimpar.addActionListener(e -> limparCampos());
    }

    private void calcularIMC() {

        try {

            double peso = Double.parseDouble(
                txtPeso.getText().trim().replace(",", ".")
            );

            double altura = Double.parseDouble(
                txtAltura.getText().trim().replace(",", ".")
            );

            if (peso <= 0 || altura <= 0) {
                JOptionPane.showMessageDialog(
                    this,
                    "Digite valores maiores que zero!"
                );
                return;
            }

            double imc = peso / (altura * altura);

            String classificacao;

            if (imc < 18.5) {
                classificacao = "Abaixo do peso";

            } else if (imc < 25.0) {
                classificacao = "Peso normal";

            } else if (imc < 30.0) {
                classificacao = "Sobrepeso";

            } else {
                classificacao = "Obesidade";
            }

            lblResultado.setText(String.format(
                java.util.Locale.forLanguageTag("pt-BR"),
                "IMC: %.2f - %s",
                imc,
                classificacao
            ));

        } catch (NumberFormatException erro) {

            JOptionPane.showMessageDialog(
                this,
                "Digite o peso e a altura corretamente!"
            );
        }
    }

    private void limparCampos() {

        txtPeso.setText("");
        txtAltura.setText("");
        lblResultado.setText("Resultado aparecerá aqui");

        txtPeso.requestFocus();
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new TelaIMC().setVisible(true);
        });
    }
}

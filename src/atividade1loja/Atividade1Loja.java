package atividade1loja;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Atividade1Loja extends JFrame {

    private JLabel lblVenda;
    private JTextField txtVenda;
    private JButton btnCalcular;

    public Atividade1Loja() {

        setTitle("Controle de Vendas");
        setSize(350, 150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new FlowLayout());

        lblVenda = new JLabel("Valor da venda:");
        txtVenda = new JTextField(15);
        btnCalcular = new JButton("Calcular");

        add(lblVenda);
        add(txtVenda);
        add(btnCalcular);

        btnCalcular.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                try {

                    if (txtVenda.getText().trim().isEmpty()) {
                        JOptionPane.showMessageDialog(null,
                                "Informe o valor da venda.");
                        return;
                    }

                    double venda = Double.parseDouble(txtVenda.getText());

                    if (venda < 0) {
                        JOptionPane.showMessageDialog(null,
                                "O valor da venda não pode ser negativo.");
                        return;
                    }

                    if (venda > 500) {

                        String entrada = JOptionPane.showInputDialog(
                                "Informe o percentual de desconto:");

                        if (entrada == null) {
                            return;
                        }

                        double desconto = Double.parseDouble(entrada);

                        if (desconto < 0 || desconto > 100) {
                            JOptionPane.showMessageDialog(null,
                                    "Desconto inválido.");
                            return;
                        }

                        venda = venda - (venda * desconto / 100);
                    }

                    JOptionPane.showMessageDialog(null,
                            String.format("Valor final: R$ %.2f", venda));

                } catch (NumberFormatException ex) {

                    JOptionPane.showMessageDialog(null,
                            "Digite apenas números.");

                }

            }
        });

    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new Atividade1Loja().setVisible(true);
        });

    }

}
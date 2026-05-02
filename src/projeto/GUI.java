package projeto;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GUI extends JFrame implements ActionListener {
    private CaixaEletronico caixa = new CaixaEletronico();
    
    // Declaração dos botões como atributos da classe
    private JButton btnSaque, btnRelatorio, btnTotal, btnReposicao, btnCota, btnSair;

    public GUI() {
        setTitle("Caixa eletronico");
        setSize(400, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // Layout vertical para ficar igual ao PDF da UNICID
        setLayout(new GridLayout(0, 1, 10, 10)); 
        setLocationRelativeTo(null);

        // --- MÓDULO CLIENTE ---
        add(new JLabel("  Modulo do Cliente:", JLabel.LEFT));
        btnSaque = new JButton("Efetuar Saque");
        btnSaque.addActionListener(this);
        add(btnSaque);

        // --- MÓDULO ADMINISTRADOR ---
        add(new JLabel("  Modulo do Administrador:", JLabel.LEFT));
        btnRelatorio = new JButton("Relatorio de Cedulas");
        btnTotal = new JButton("Valor total disponivel");
        btnReposicao = new JButton("Reposicao de Cedulas");
        btnCota = new JButton("Cota Minima");
        
        btnRelatorio.addActionListener(this);
        btnTotal.addActionListener(this);
        btnReposicao.addActionListener(this);
        btnCota.addActionListener(this);
        
        add(btnRelatorio); 
        add(btnTotal); 
        add(btnReposicao); 
        add(btnCota);

        // --- MÓDULO AMBOS ---
        add(new JLabel("  Modulo de Ambos:", JLabel.LEFT));
        btnSair = new JButton("Sair");
        btnSair.addActionListener(this);
        add(btnSair);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnSaque) {
            String val = JOptionPane.showInputDialog(this, "Valor do Saque:");
            if (val != null && !val.isEmpty()) {
                JOptionPane.showMessageDialog(this, caixa.sacar(Integer.parseInt(val)));
            }
        } else if (e.getSource() == btnRelatorio) {
            JOptionPane.showMessageDialog(this, caixa.pegaRelatorioCedulas());
        } else if (e.getSource() == btnTotal) {
            JOptionPane.showMessageDialog(this, caixa.pegaValorTotalDisponivel());
        } else if (e.getSource() == btnReposicao) {
            String nota = JOptionPane.showInputDialog(this, "Valor da nota (2, 5, 10, 20, 50, 100):");
            String qtd = JOptionPane.showInputDialog(this, "Quantidade:");
            if (nota != null && qtd != null) {
                JOptionPane.showMessageDialog(this, caixa.reposicaoCedulas(Integer.parseInt(nota), Integer.parseInt(qtd)));
            }
        } else if (e.getSource() == btnCota) {
            String cota = JOptionPane.showInputDialog(this, "Valor da Cota Mínima:");
            if (cota != null) {
                JOptionPane.showMessageDialog(this, caixa.armazenaCotaMinima(Integer.parseInt(cota)));
            }
        } else if (e.getSource() == btnSair) {
            // Exibe o extrato final conforme exigido no projeto
            JOptionPane.showMessageDialog(this, caixa.gerarExtratoFinal());
            System.exit(0);
        }
    }

    public static void main(String[] args) {
        new GUI();
    }
}
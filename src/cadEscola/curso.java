package cadEscola;

import java.awt.EventQueue;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.*;
import java.sql.*;

public class curso {

    private JFrame frmEscola;  
    private JTextField txtIdCurso;
    private JTextField txtDescricao;
    private JTable table;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                curso window = new curso();
                window.frmEscola.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public curso() {
        initialize();
    }

    private void initialize() {
        frmEscola = new JFrame();
        frmEscola.setResizable(false);
        frmEscola.getContentPane().setBackground(new Color(255, 191, 223));
        frmEscola.setTitle("Cadastro de Cursos");
        frmEscola.setBounds(100, 100, 710, 566);
        frmEscola.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frmEscola.getContentPane().setLayout(null);

        JLabel lblDescricao = new JLabel("Descrição:");
        lblDescricao.setFont(new Font("Arial", Font.PLAIN, 11));
        lblDescricao.setForeground(Color.WHITE);
        lblDescricao.setBounds(30, 73, 89, 14);
        frmEscola.getContentPane().add(lblDescricao);

        JLabel lblIdCurso = new JLabel("ID Curso:");
        lblIdCurso.setFont(new Font("Arial", Font.PLAIN, 11));
        lblIdCurso.setForeground(Color.WHITE);
        lblIdCurso.setBounds(30, 45, 89, 14);
        frmEscola.getContentPane().add(lblIdCurso);

        txtIdCurso = new JTextField();
        txtIdCurso.setEditable(false);  // AUTO_INCREMENT
        txtIdCurso.setBounds(109, 43, 120, 17);
        frmEscola.getContentPane().add(txtIdCurso);

        txtDescricao = new JTextField();
        txtDescricao.setBounds(109, 71, 120, 17);
        frmEscola.getContentPane().add(txtDescricao);

        JButton btnCriarTabela = new JButton("Criar tabela");
        btnCriarTabela.setBounds(364, 175, 146, 23);
        btnCriarTabela.addActionListener(e -> {
            try (Connection conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/escola2", "root", "");
                 Statement stmt = conn.createStatement()) {

                stmt.execute("CREATE TABLE IF NOT EXISTS curso ("
                        + "idCurso INT AUTO_INCREMENT PRIMARY KEY, "
                        + "descricao VARCHAR(50) NOT NULL);");

                JOptionPane.showMessageDialog(null, "Tabela curso criada com sucesso!");
            } catch (SQLException err) {
                err.printStackTrace();
                JOptionPane.showMessageDialog(null, "Erro ao criar tabela curso");
            }
            carregarTabela();

        });
        frmEscola.getContentPane().add(btnCriarTabela);

        JButton btnInserir = new JButton("Inserir");
        btnInserir.setBounds(130, 98, 99, 23);
        btnInserir.addActionListener(e -> {
            if (txtDescricao.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Informe a descrição!");
                return;
            }

            try (Connection conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/escola2", "root", "");
                 PreparedStatement ps = conn.prepareStatement(
                         "INSERT INTO curso (descricao) VALUES (?)")) {

                ps.setString(1, txtDescricao.getText().trim());
                ps.executeUpdate();
                carregarTabela();

            } catch (SQLException err) {
                err.printStackTrace();
                JOptionPane.showMessageDialog(null, "Erro ao inserir Curso!");
            }
            
            carregarTabela();
   		    Limpar();
        });
        frmEscola.getContentPane().add(btnInserir);

        JButton btnAlterar = new JButton("Alterar");
        btnAlterar.setBounds(129, 151, 100, 23);
        btnAlterar.addActionListener(e -> {
            if (txtIdCurso.getText().trim().isEmpty() || txtDescricao.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Todos os campos devem ser preenchidos!");
                return;
            }
            try (Connection conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/escola2", "root", "");
                 PreparedStatement ps = conn.prepareStatement(
                         "UPDATE curso SET descricao=? WHERE idCurso=?")) {

                ps.setString(1, txtDescricao.getText().trim());
                ps.setInt(2, Integer.parseInt(txtIdCurso.getText().trim()));
                ps.executeUpdate();
                carregarTabela();

            } catch (SQLException err) {
                err.printStackTrace();
                JOptionPane.showMessageDialog(null, "Erro ao alterar Curso!");
            }
            
            carregarTabela();
   		    Limpar();
        });
        frmEscola.getContentPane().add(btnAlterar);

        JButton btnExcluir = new JButton("Excluir");
        btnExcluir.setBounds(130, 175, 99, 23);
        btnExcluir.addActionListener(e -> {
            if (txtIdCurso.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Informe o ID do curso!");
                return;
            }
            try (Connection conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/escola2", "root", "");
                 PreparedStatement ps = conn.prepareStatement(
                         "DELETE FROM curso WHERE idCurso=?")) {

                ps.setInt(1, Integer.parseInt(txtIdCurso.getText().trim()));
                ps.executeUpdate();
                carregarTabela();

            } catch (SQLException err) {
                err.printStackTrace();
                JOptionPane.showMessageDialog(null, "Erro ao excluir Curso! Verifique se ainda há alunos matriculados!");
            }
            
            carregarTabela();
   		    Limpar();
        });
        frmEscola.getContentPane().add(btnExcluir);

        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(30, 209, 636, 260);
        frmEscola.getContentPane().add(scrollPane);

        table = new JTable();
        table.setFont(new Font("Arial", Font.PLAIN, 11));
        table.setModel(new DefaultTableModel(
                new Object[][] {},
                new String[] {"ID Curso", "Descrição"}
        ));
        scrollPane.setViewportView(table);

        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                DefaultTableModel modelo = (DefaultTableModel) table.getModel();
                int row = table.getSelectedRow();
                txtIdCurso.setText(modelo.getValueAt(row, 0).toString());
                txtDescricao.setText(modelo.getValueAt(row, 1).toString());
            }
        });

        JButton btnCarregar = new JButton("Carregar dados");
        btnCarregar.setBounds(520, 175, 146, 23);
        btnCarregar.addActionListener(e -> carregarTabela());
        frmEscola.getContentPane().add(btnCarregar);
        
        JButton btnLimpar = new JButton("Limpar");
        btnLimpar.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		 Limpar();
        	}
        });
        btnLimpar.setBounds(19, 98, 100, 23);
        frmEscola.getContentPane().add(btnLimpar);

        JLabel lblNewLabel = new JLabel("");
        lblNewLabel.setIcon(new ImageIcon(curso.class.getResource("/cadEscola/wllpp(1).png")));
        lblNewLabel.setBounds(0, 0, 706, 537);
        frmEscola.getContentPane().add(lblNewLabel);
    }

    public void carregarTabela() {
        try (Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/escola2", "root", "");
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM curso")) {

            DefaultTableModel modelo = (DefaultTableModel) table.getModel();
            modelo.setRowCount(0);
            while (rs.next()) {
                modelo.addRow(new Object[] {
                        rs.getInt("idCurso"),
                        rs.getString("descricao")
                });
            }

        } catch (SQLException err) {
            err.printStackTrace();
            JOptionPane.showMessageDialog(null, "Erro ao carregar dados");
        }
    }

    public void Limpar() {
        txtIdCurso.setText("");
        txtDescricao.setText("");
    }    
    

	public void setVisible(boolean b) {
        try {
            curso window = new curso();
            window.frmEscola.setVisible(true);
        } catch (Exception e) {
            e.printStackTrace();
        }		
	}
}
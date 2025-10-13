package cadEscola;

import java.awt.EventQueue;
import javax.swing.JOptionPane;
import javax.swing.JFrame;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.ButtonGroup;
import java.awt.Color;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.JScrollPane;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.ImageIcon;
import java.awt.Font;

public class escola {

    private JFrame frmEscola;  
    private final ButtonGroup buttonGroup = new ButtonGroup();
    private JTextField txtMatricula;
    private JTextField txtCurso_IdCurso;
    private JTextField txtNome;
    private JTextField txtTelefone;
    private JTextField txtDataNasc;
    private JTextField txtValorMens;
    private JTable table;

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    escola window = new escola();
                    window.getFrmCadastroDeFuncionarios().setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public escola() {
        initialize();
    }

    public JFrame getFrmCadastroDeFuncionarios() {
        return frmEscola;
    }

    private void initialize() {
        frmEscola = new JFrame();
        frmEscola.setResizable(false);
        frmEscola.getContentPane().setBackground(new Color(255, 191, 223));
        frmEscola.setTitle("Cadastro de Alunos");
        frmEscola.setBounds(100, 100, 1025, 582);
        frmEscola.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frmEscola.getContentPane().setLayout(null);

        JLabel lblMatricula = new JLabel("Matrícula:");
        lblMatricula.setFont(new Font("Arial", Font.PLAIN, 11));
        lblMatricula.setForeground(new Color(255, 255, 255));
        lblMatricula.setBounds(256, 108, 100, 14);
        frmEscola.getContentPane().add(lblMatricula);

        JLabel lblNome = new JLabel("Nome:");
        lblNome.setFont(new Font("Arial", Font.PLAIN, 11));
        lblNome.setForeground(new Color(255, 255, 255));
        lblNome.setBounds(30, 108, 46, 14);
        frmEscola.getContentPane().add(lblNome);

        JLabel lblCurso_IdCurso = new JLabel("ID Curso:");
        lblCurso_IdCurso.setFont(new Font("Arial", Font.PLAIN, 11));
        lblCurso_IdCurso.setForeground(new Color(255, 255, 255));
        lblCurso_IdCurso.setBounds(256, 151, 130, 14);
        frmEscola.getContentPane().add(lblCurso_IdCurso);

        txtMatricula = new JTextField();
        txtMatricula.setBounds(266, 123, 120, 17);
        frmEscola.getContentPane().add(txtMatricula);
        txtMatricula.setColumns(10);

        txtCurso_IdCurso = new JTextField();
        txtCurso_IdCurso.setBounds(266, 167, 120, 17);
        txtCurso_IdCurso.setColumns(10);
        frmEscola.getContentPane().add(txtCurso_IdCurso);

        txtNome = new JTextField();
        txtNome.setBounds(40, 123, 120, 17);
        txtNome.setColumns(10);
        frmEscola.getContentPane().add(txtNome);

        JButton btnCriarTabela = new JButton("Criar tabela");
        btnCriarTabela.setFont(new Font("Arial", Font.PLAIN, 11));
        btnCriarTabela.setBounds(830, 472, 146, 23);
        btnCriarTabela.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    Connection conn = DriverManager.getConnection(
                        "jdbc:mysql://localhost:3306/escola2", "root", "");
                    Statement stmt = conn.createStatement();

                    stmt.execute("CREATE TABLE IF NOT EXISTS aluno ("
                            + "matricula INT PRIMARY KEY, "
                            + "Curso_idCurso INT, "
                            + "nome VARCHAR(50), "
                            + "telefone VARCHAR(50), "
                            + "dataNasc VARCHAR(50), "
                            + "valorMensalidade DECIMAL(10,2), "
                            + "CONSTRAINT fk_curso_aluno FOREIGN KEY (Curso_idCurso) REFERENCES Curso (idcurso)"
                            + ");");

                    stmt.close();
                    conn.close(); 

                } catch (SQLException err) {
                    err.printStackTrace();
                    JOptionPane.showMessageDialog(null, "Erro ao criar tabela Aluno");
                }
                carregarTabela();
            }
        });
        frmEscola.getContentPane().add(btnCriarTabela);

        JButton btnInserir = new JButton("Inserir");
        btnInserir.setFont(new Font("Arial", Font.PLAIN, 11));
        btnInserir.setBounds(40, 250, 346, 23);
        btnInserir.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (txtMatricula.getText().isEmpty() || txtCurso_IdCurso.getText().isEmpty() ||
                    txtValorMens.getText().isEmpty() || txtDataNasc.getText().isEmpty() || 
                    txtTelefone.getText().isEmpty() || txtNome.getText().isEmpty()) {
                    
                    JOptionPane.showMessageDialog(null, "Todos os campos devem ser preenchidos!");
                    return;
                }

                try {
                    int matricula = Integer.parseInt(txtMatricula.getText());
                    int idCurso = Integer.parseInt(txtCurso_IdCurso.getText());
                    String nome = txtNome.getText();
                    String telefone = txtTelefone.getText();
                    String dataNasc = txtDataNasc.getText(); 
                    double valorMensalidade = Double.parseDouble(txtValorMens.getText());

                    Connection conn = DriverManager.getConnection(
                        "jdbc:mysql://localhost:3306/escola2", "root", "");

                    String sql = "INSERT INTO aluno (matricula, Curso_idCurso, nome, telefone, dataNasc, valorMensalidade) VALUES (?, ?, ?, ?, ?, ?)"; 

                    PreparedStatement ps = conn.prepareStatement(sql);
                    ps.setInt(1, matricula);
                    ps.setInt(2, idCurso);
                    ps.setString(3, nome);
                    ps.setString(4, telefone); 
                    ps.setString(5, dataNasc);
                    ps.setDouble(6, valorMensalidade);

                    ps.executeUpdate(); 
                    ps.close();
                    conn.close();

                } catch (SQLException err) {
                    err.printStackTrace();
                    JOptionPane.showMessageDialog(null, "Erro ao inserir aluno! Verifique se ID Curso está correto!");
                }
                
                carregarTabela();
                
            }
        });
        frmEscola.getContentPane().add(btnInserir);

        JButton btnAlterar = new JButton("Alterar");
        btnAlterar.setFont(new Font("Arial", Font.PLAIN, 11));
        btnAlterar.setBounds(297, 300, 89, 23);
        btnAlterar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (txtMatricula.getText().isEmpty() || txtCurso_IdCurso.getText().isEmpty() ||
                    txtValorMens.getText().isEmpty() || txtDataNasc.getText().isEmpty() || 
                    txtTelefone.getText().isEmpty() || txtNome.getText().isEmpty()) {
                    
                    JOptionPane.showMessageDialog(null, "Todos os campos devem ser preenchidos!");
                    return;
                }

                try {
                    int matricula = Integer.parseInt(txtMatricula.getText());
                    int Curso_idCurso = Integer.parseInt(txtCurso_IdCurso.getText());
                    String nome = txtNome.getText();
                    String telefone = txtTelefone.getText();
                    String dataNasc = txtDataNasc.getText(); 
                    double valorMensalidade = Double.parseDouble(txtValorMens.getText());

                    Connection conn = DriverManager.getConnection(
                        "jdbc:mysql://localhost:3306/escola2", "root", "");

                    String sql = "UPDATE aluno SET Curso_idCurso=?, nome=?, telefone=?, dataNasc=?, valorMensalidade=? WHERE matricula=?"; 

                    PreparedStatement ps = conn.prepareStatement(sql);
                    ps.setInt(1, Curso_idCurso);
                    ps.setString(2, nome);
                    ps.setString(3, telefone); 
                    ps.setString(4, dataNasc);
                    ps.setDouble(5, valorMensalidade);
                    ps.setInt(6, matricula);

                    ps.executeUpdate(); 
                    ps.close();
                    conn.close();

                    JOptionPane.showMessageDialog(null, "Cadastro alterado com sucesso!");

                } catch (SQLException err) {
                    err.printStackTrace();
                    JOptionPane.showMessageDialog(null, "Erro ao alterar cadastro!");
                }
                
                carregarTabela();
       		    limpar();
            }
        });
        frmEscola.getContentPane().add(btnAlterar);

        JButton btnExcluir = new JButton("Excluir");
        btnExcluir.setFont(new Font("Arial", Font.PLAIN, 11));
        btnExcluir.setBounds(297, 325, 89, 23);
        btnExcluir.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (txtMatricula.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Informe a matrícula para excluir!");
                    return;
                }

                try {
                    int matricula = Integer.parseInt(txtMatricula.getText()); 

                    Connection conn = DriverManager.getConnection(
                        "jdbc:mysql://localhost:3306/escola2", "root", "");

                    String sql = "DELETE FROM aluno WHERE matricula = ?";

                    PreparedStatement ps = conn.prepareStatement(sql);
                    ps.setInt(1, matricula);

                    ps.executeUpdate(); 
                    ps.close();
                    conn.close();

                } catch (SQLException err) {
                    err.printStackTrace();
                    JOptionPane.showMessageDialog(null, "Erro ao excluir dados!");
                }
                
                carregarTabela();
       		    limpar();

            }
        });
        frmEscola.getContentPane().add(btnExcluir);

        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(453, 45, 523, 416);
        frmEscola.getContentPane().add(scrollPane);
        
        table = new JTable();
        table.setFont(new Font("Arial", Font.PLAIN, 11));
        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                DefaultTableModel modelo = (DefaultTableModel)table.getModel();
                txtMatricula.setText(modelo.getValueAt(table.getSelectedRow(), 0).toString());
                txtCurso_IdCurso.setText(modelo.getValueAt(table.getSelectedRow(), 1).toString());
                txtNome.setText(modelo.getValueAt(table.getSelectedRow(), 2).toString());
                txtTelefone.setText(modelo.getValueAt(table.getSelectedRow(), 3).toString());
                txtDataNasc.setText(modelo.getValueAt(table.getSelectedRow(), 4).toString());
                txtValorMens.setText(modelo.getValueAt(table.getSelectedRow(), 5).toString());        		
            }
        });
        table.setModel(new DefaultTableModel(
            new Object[][] {},
            new String[] {
                "Matr\u00EDcula", "ID Curso", "Nome", "Telefone", "Nascimento", "Mensalidade"
            }
        ));
        scrollPane.setViewportView(table);
        
        JButton btnCarregar = new JButton("Carregar dados");
        btnCarregar.setFont(new Font("Arial", Font.PLAIN, 11));
        btnCarregar.setBounds(830, 498, 146, 23);
        btnCarregar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    Connection conn = DriverManager.getConnection(
                        "jdbc:mysql://localhost:3306/escola2", "root", "");
                    Statement stmt = conn.createStatement();
                    ResultSet retorno = stmt.executeQuery("SELECT * FROM aluno"); 

                    DefaultTableModel modelo = (DefaultTableModel) table.getModel();
                    modelo.setRowCount(0); 
                    while (retorno.next()) {
                        modelo.addRow(new Object[] {
                            retorno.getInt("matricula"),
                            retorno.getInt("Curso_idCurso"),
                            retorno.getString("nome"),
                            retorno.getString("telefone"),
                            retorno.getString("dataNasc"),
                            retorno.getDouble("valorMensalidade"),
                        });
                    }

                    retorno.close();
                    stmt.close();
                    conn.close();

                } catch (SQLException err) {
                    err.printStackTrace();
                    JOptionPane.showMessageDialog(null, "Erro ao carregar dados");
                }
       		    limpar();
            }
        });
        
        JButton btnLimpar = new JButton("Limpar");
        btnLimpar.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		 limpar();
        	}
        });
        btnLimpar.setFont(new Font("Arial", Font.PLAIN, 11));
        btnLimpar.setBounds(40, 300, 89, 23);
        frmEscola.getContentPane().add(btnLimpar);
        frmEscola.getContentPane().add(btnCarregar);
        
        JLabel lblTelefone = new JLabel("Telefone:");
        lblTelefone.setFont(new Font("Arial", Font.PLAIN, 11));
        lblTelefone.setForeground(new Color(255, 255, 255));
        lblTelefone.setBounds(30, 151, 100, 14);
        frmEscola.getContentPane().add(lblTelefone);
        
        txtTelefone = new JTextField();
        txtTelefone.setBounds(40, 167, 120, 17);
        txtTelefone.setColumns(10);
        frmEscola.getContentPane().add(txtTelefone);
        
        JLabel lblDataNasc = new JLabel("Nascimento:");
        lblDataNasc.setFont(new Font("Arial", Font.PLAIN, 11));
        lblDataNasc.setForeground(new Color(255, 255, 255));
        lblDataNasc.setBounds(30, 195, 191, 14);
        frmEscola.getContentPane().add(lblDataNasc);
        
        txtDataNasc = new JTextField();
        txtDataNasc.setBounds(40, 212, 120, 17);
        txtDataNasc.setColumns(10);
        frmEscola.getContentPane().add(txtDataNasc);
        
        JLabel lblValorMens = new JLabel("Mensalidade:");
        lblValorMens.setFont(new Font("Arial", Font.PLAIN, 11));
        lblValorMens.setForeground(new Color(255, 255, 255));
        lblValorMens.setBounds(256, 195, 198, 14);
        frmEscola.getContentPane().add(lblValorMens);
        
        txtValorMens = new JTextField();
        txtValorMens.setBounds(266, 212, 120, 17);
        txtValorMens.setColumns(10);
        frmEscola.getContentPane().add(txtValorMens);
        
        JLabel lblNewLabel = new JLabel("");
        lblNewLabel.setIcon(new ImageIcon(escola.class.getResource("/cadEscola/wllpp(2).png")));
        lblNewLabel.setBounds(-25, -12, 1343, 596);
        frmEscola.getContentPane().add(lblNewLabel);
        
        JButton btnAlterar_1 = new JButton("Alterar");
        btnAlterar_1.setFont(new Font("Arial", Font.PLAIN, 11));
        btnAlterar_1.setBounds(297, 300, 89, 23);
        frmEscola.getContentPane().add(btnAlterar_1);
    }
    
    
    public void carregarTabela() {
        try {
            Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/escola2", "root", "");
            Statement stmt = conn.createStatement();
            ResultSet retorno = stmt.executeQuery("SELECT * FROM aluno"); 

            DefaultTableModel modelo = (DefaultTableModel) table.getModel();
            modelo.setRowCount(0); 
            while (retorno.next()) {
                modelo.addRow(new Object[] {
                    retorno.getInt("matricula"),
                    retorno.getInt("Curso_idCurso"),
                    retorno.getString("nome"),
                    retorno.getString("telefone"),
                    retorno.getString("dataNasc"),
                    retorno.getDouble("valorMensalidade"),
                });
            }

            retorno.close();
            stmt.close();
            conn.close();

        } catch (SQLException err) {
            err.printStackTrace();
            JOptionPane.showMessageDialog(null, "Erro ao carregar dados");
        }
    }

    
    public void limpar() {
        txtMatricula.setText("");
        txtCurso_IdCurso.setText("");
        txtNome.setText("");
        txtTelefone.setText("");
        txtDataNasc.setText("");
        txtValorMens.setText(""); 
    }
    
	public void setVisible(boolean b) {
        try {
            escola window = new escola();
            window.getFrmCadastroDeFuncionarios().setVisible(true);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }		
}

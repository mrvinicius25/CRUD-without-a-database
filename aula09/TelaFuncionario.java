package aula09;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;

public class TelaFuncionario implements ActionListener{
	Funcionario fun;
	ListaFuncionario lista = new ListaFuncionario();
	int cod = 0;
	JFrame tela = new JFrame("Cadastrar Funcionario");
	JPanel painel = new JPanel();
	JLabel lbcod = new JLabel("Codigo: ");
	JLabel lbnome = new JLabel("Nome: ");
	JLabel lbidade = new JLabel("Idade: ");
	JLabel lbsal= new JLabel("Salario");
	
	JTextField txtcod = new JTextField();
	JTextField txtnome = new JTextField();
	JTextField txtidade = new JTextField();
	JTextField txtsal = new JTextField();
	
	JButton btsalvar = new JButton("Salvar");
	JButton btlistar = new JButton("Listar");
	JButton btpesq = new JButton("Pesquisar");
	JButton btalterar  = new JButton("Alterar");
	JButton btexcluir = new JButton("Excluir");
	
	void criarTela() {
		tela.setSize(400, 500);;
		painel.setLayout(null);
		tela.setLocation(400, 200);
		
		lbcod.setBounds(20, 10, 70, 30);
		txtcod.setBounds(130, 10, 200, 30);
		txtcod.disable();
		lbnome.setBounds(20, 60, 70, 30);
		txtnome.setBounds(130, 60, 200, 30);
		lbidade.setBounds(20, 110, 70, 30);
		txtidade.setBounds(130, 110, 200, 30);
		lbsal.setBounds(20, 160, 70, 30);
		txtsal.setBounds(130, 160, 200, 30);
		
		btsalvar.setBounds(20,210, 150,30);
		btsalvar.addActionListener(this);// método de ação
		btlistar.setBounds(210,210, 150,30);
		btlistar.addActionListener(this);
		btpesq.setBounds(20,260, 100,30);
		btpesq.addActionListener(this);
		btalterar.setBounds(140,260, 100,30);
		btalterar.addActionListener(this);
		btexcluir.setBounds(260,260, 100,30);
		btexcluir.addActionListener(this);
		
		painel.add(lbcod);
		painel.add(txtcod);
		painel.add(lbnome);
		painel.add(txtnome);
		painel.add(lbidade);
		painel.add(txtidade);
		painel.add(lbsal);
		painel.add(txtsal);
		painel.add(btsalvar);
		painel.add(btlistar);
		painel.add(btpesq);
		painel.add(btalterar);
		painel.add(btexcluir);
		
		tela.getContentPane().add(painel);
		tela.setVisible(true);
		
	}
	
	public static void main(String[] args) {
		TelaFuncionario tf = new TelaFuncionario();
		tf.criarTela();
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if(e.getSource() == btsalvar) {
			String n = txtnome.getText();
			Integer idade = Integer.parseInt(txtidade.getText());
			Double sal = Double.parseDouble(txtsal.getText());
			
			fun = new Funcionario(cod, n, idade, sal);
			
			lista.salvar(fun);
			
			JOptionPane.showMessageDialog(null, "Salvo com sucesso");
			cod++;
			txtnome.setText("");
			txtidade.setText("");
			txtsal.setText("");
			
			txtcod.enable();
		}
		if(e.getSource()== btlistar) {
			for(Funcionario f : lista.listAll())
			JOptionPane.showMessageDialog(null, "O código: "+ f.getCodigo()
												+ "\nO nome: "+f.getNome()
												+"\nA idade: "+f.getIdade()
												+"\nO salario: "+f.getSalario());
		}
		if(e.getSource() == btpesq) {
			Integer x = Integer.parseInt(txtcod.getText());
			
			fun = lista.pesquisar(x);
			
			txtnome.setText(fun.getNome());
			txtidade.setText(String.valueOf(fun.getIdade()));
			txtsal.setText(String.valueOf(fun.getSalario()));
			
			/*DefaultTableModel modelo = (DefaultTableModel) tabela.getModel();
			for (Funcioario f: lista.listaAll()) {
            modelo.addRow(new Object[]{
                f.getCodigo("Codigo: "),
                f.getString("nome"),
                f.getString("email")
            });
        }
			*/
		}
		if(e.getSource() == btalterar) {
			Integer x = Integer.parseInt(txtcod.getText());
			fun = lista.pesquisar(x);
			String n = txtnome.getText();
			Integer idade = Integer.parseInt(txtidade.getText());
			Double sal = Double.parseDouble(txtsal.getText());
			
			fun.setNome(n);
			fun.setIdade(idade);
			fun.setSalario(sal);
			
			lista.alterar(x, fun);
			
			JOptionPane.showMessageDialog(null, "Alteração realizada com sucesso!!");
			txtnome.setText("");
			txtidade.setText("");
			txtsal.setText("");
		}
		if(e.getSource() == btexcluir) {
			Integer x = Integer.parseInt(txtcod.getText());
			lista.pesquisar(x);
			lista.excluir(x);
			JOptionPane.showMessageDialog(null, "Objeto deletado com scuesso!!");
			txtnome.setText("");
			txtidade.setText("");
			txtsal.setText("");
		}
	} 
	
}

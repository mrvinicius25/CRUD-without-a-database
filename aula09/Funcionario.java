package aula09;

public class Funcionario {
	private Integer codigo;
	private String nome;
	private Integer idade;
	private Double salario;
	
	Funcionario(){
		
	}

	public Funcionario(Integer codigo, String nome, Integer idade, Double salario) {
		super();
		this.codigo = codigo;
		this.nome = nome;
		this.idade = idade;
		this.salario = salario;
	}

	public Integer getCodigo() {
		return codigo;
	}

	public void setCodigo(Integer codigo) {
		this.codigo = codigo;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public Integer getIdade() {
		return idade;
	}

	public void setIdade(Integer idade) {
		this.idade = idade;
	}

	public Double getSalario() {
		return salario;
	}

	public void setSalario(Double salario) {
		this.salario = salario;
	}
	
	
}

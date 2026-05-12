package aula09;

import java.util.ArrayList;
import java.util.List;

public class ListaFuncionario {
	
	List<Funcionario>  listfun = new ArrayList<Funcionario>();
	Funcionario fun;
	
	public void salvar(Funcionario funcionario) {
		listfun.add(funcionario);	
	}
	
	public Funcionario pesquisar(Integer x) {
		fun = listfun.get(x);
		return fun;
	}
	
	public void alterar(Integer x, Funcionario funcionario) {
		listfun.set(x, funcionario);
	}
	
	public void excluir(Integer x) {
		listfun.remove(x);
	}
	public List<Funcionario> listAll(){
		
		return new ArrayList<>(listfun);
	}
}

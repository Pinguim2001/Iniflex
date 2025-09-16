package iniflex;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class Funcionario extends Pessoa{
	public BigDecimal salario;
	public String funcao;
	
	public Funcionario() {
	}
	public Funcionario(String nome, LocalDate dataNascimento, BigDecimal salario, String funcao) {
		super(nome, dataNascimento);
		this.salario = salario;
		this.funcao = funcao;
	}
	
	public BigDecimal getSalario() {
		return salario;
	}
	public void setSalario(BigDecimal salario) {
		this.salario = salario;
	}
	public String getFuncao() {
		return funcao;
	}
	public void setFuncao(String funcao) {
		this.funcao = funcao;
	}
	@Override
	public String toString() {
		String dateFormatter = getDataNascimento().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
		String salarioFormatter = NumberFormat.getCurrencyInstance(new Locale("pt", "BR")).format(getSalario());
		
		return "Nome = " + nome + "\n"
				+ "Data Nascimento = " + dateFormatter + "\n"
				+ "Salario = " + salarioFormatter + "\n"
				+ "Funcao = " + funcao + "\n" ;
	}
	
	
	
	

	
	
}

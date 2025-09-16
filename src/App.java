package iniflex;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class App {

	public static void main(String[] args) {
		List<Funcionario> funcionarios = new ArrayList<>();
		
		funcionarios.add(new Funcionario("Maria", LocalDate.of(2000, 10, 18), new BigDecimal("2009.44"), "Operador"));
		funcionarios.add(new Funcionario("João", LocalDate.of(1990, 05, 12), new BigDecimal("2284.38"), "Operador"));
		funcionarios.add(new Funcionario("Caio", LocalDate.of(1961, 05, 02), new BigDecimal("9836.14"), "Coordenador"));
		funcionarios.add(new Funcionario("Miguel", LocalDate.of(1988, 10, 14), new BigDecimal("19119.88"), "Diretor"));
		funcionarios.add(new Funcionario("Alice", LocalDate.of(1995, 01, 05), new BigDecimal("2234.68"), "Recepcionista"));
		funcionarios.add(new Funcionario("Heitor", LocalDate.of(1999, 11, 19), new BigDecimal("1582.72"), "Operador"));
		funcionarios.add(new Funcionario("Arthur", LocalDate.of(1993, 03, 31), new BigDecimal("4071.84"), "Contador"));
		funcionarios.add(new Funcionario("Laura", LocalDate.of(1994, 07, 8), new BigDecimal("3017.45"), "Gerente"));
		funcionarios.add(new Funcionario("Heloísa", LocalDate.of(2003, 05, 24), new BigDecimal("1606.85"), "Eletricista"));
		funcionarios.add(new Funcionario("Helena", LocalDate.of(1996, 9, 02), new BigDecimal("2799.93"), "Gerente"));
		
		

		funcionarios.removeIf(f -> f.getNome().equalsIgnoreCase("João"));
		
		System.out.println("Funcionários: ");
		funcionarios.forEach(System.out::println);
		
		funcionarios.forEach(f -> f.setSalario(f.getSalario().multiply(new BigDecimal("1.10"))));
		
		Map<String, List<Funcionario>> fucionariosPorFuncao = funcionarios.stream()
				.collect(Collectors.groupingBy(Funcionario::getFuncao));
		
		System.out.println("Agrupamento: \n");
		fucionariosPorFuncao.forEach((funcao, lista) -> {
			System.out.println("Função: " + funcao);
			lista.forEach(System.out::println);
		});
		
		System.out.println("Aniversariantes meses 10 e 12:\n");
		funcionarios.stream().filter(f-> f.getDataNascimento().getMonthValue() == 10 || 
										f.getDataNascimento().getMonthValue() == 12)
		.forEach(System.out::println);
		
		Funcionario maiorIdade = funcionarios.stream()
				.min(Comparator.comparing(Funcionario::getDataNascimento))
				.orElse(null);
		
		if (maiorIdade != null) {
			int idade = LocalDate.now().getYear() - maiorIdade.getDataNascimento().getYear();
			System.out.println("Esse é o mais velho: " + maiorIdade.getNome());
		}
		
		System.out.println("Em ordem Alfabética:\n");
		funcionarios.stream().sorted(Comparator.comparing(Funcionario::getNome))
				.forEach(System.out::println);
		
		BigDecimal totalSalarios = funcionarios.stream()
                .map(Funcionario::getSalario)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        System.out.println("\nTotal de salários: " + java.text.NumberFormat.getCurrencyInstance(new java.util.Locale("pt", "BR")).format(totalSalarios));
	
        BigDecimal salarioMinimo = new BigDecimal("1212.00");
        System.out.println("\n Salários mínimos: \n");
        funcionarios.forEach(f -> {
            BigDecimal qtdSalariosMinimos = f.getSalario().divide(salarioMinimo, 2, BigDecimal.ROUND_HALF_UP);
            System.out.println(f.getNome() + " ganha " + qtdSalariosMinimos + " salários mínimos");
        });
        
	}

}

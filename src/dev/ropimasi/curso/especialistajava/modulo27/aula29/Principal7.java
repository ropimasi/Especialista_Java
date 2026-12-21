package dev.ropimasi.curso.especialistajava.modulo27.aula29;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import dev.ropimasi.curso.especialistajava.modulo27.aula29.comercial.ServicoDeVenda;
import dev.ropimasi.curso.especialistajava.modulo27.aula29.comercial.Venda;



public class Principal7 {

	public static void main(String[] args) {
		var servicoDeVenda = new ServicoDeVenda();
		List<Venda> vendas = servicoDeVenda.obterTodas();

//		Map<String, Long> vendasRealizadasPorCliente = new HashMap<>();
//
//		for (Venda venda : vendas) {
//			if (venda.isFechada()) {
//				String nomeCliente = venda.getCliente().nome();
//				Long quantidadeVendas = vendasRealizadasPorCliente.get(nomeCliente);
//				if (quantidadeVendas == null) {
//					quantidadeVendas = 0L;
//				}
//
//				vendasRealizadasPorCliente.put(nomeCliente, quantidadeVendas + 1);
//			}
//		}
//
//		System.out.println(vendasRealizadasPorCliente);

		// Utilizando stream.
		Map<String, Long> vendasRealizadasPorClienteStream = vendas.stream()
				.filter(Venda::isFechada)
				.map(venda -> venda.getCliente().nome())
				.collect(Collectors.groupingBy(nomeCliente -> nomeCliente, Collectors.counting()));
		
		System.out.println(vendasRealizadasPorClienteStream);
	}

}

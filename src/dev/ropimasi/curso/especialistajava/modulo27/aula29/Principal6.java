package dev.ropimasi.curso.especialistajava.modulo27.aula29;

import dev.ropimasi.curso.especialistajava.modulo27.aula29.comercial.ServicoDeVenda;
import dev.ropimasi.curso.especialistajava.modulo27.aula29.comercial.Venda;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Principal6 {

    public static void main(String[] args) {
        var servicoDeVenda = new ServicoDeVenda();
        List<Venda> vendas = servicoDeVenda.obterTodas();

//        List<String> clientes = new ArrayList<>();
//
//        for (Venda venda : vendas) {
//            if (venda.isFechada()) {
//                if (!clientes.contains(venda.getCliente().nome())) {
//                    clientes.add(venda.getCliente().nome());
//                }
//            }
//        }
//
//        Collections.sort(clientes);
//        
//        System.out.println(clientes);
        
        
        // Utilizando stream.
		List<String> clientesStream = vendas.stream()
				.filter(Venda::isFechada)
				.map(venda -> venda.getCliente().nome())
				.distinct()
				.sorted()
				.toList();
		
		System.out.println(clientesStream);
    }

}

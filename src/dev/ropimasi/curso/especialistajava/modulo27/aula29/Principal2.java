package dev.ropimasi.curso.especialistajava.modulo27.aula29;

import dev.ropimasi.curso.especialistajava.modulo27.aula29.comercial.Cliente;
import dev.ropimasi.curso.especialistajava.modulo27.aula29.comercial.ServicoDeVenda;
import dev.ropimasi.curso.especialistajava.modulo27.aula29.comercial.Venda;

import java.util.*;

public class Principal2 {

    public static void main(String[] args) {
        var servicoDeVenda = new ServicoDeVenda();
        List<Venda> vendas = servicoDeVenda.obterTodas();

//        List<Cliente> clientes = new ArrayList<>();
//        for (Venda venda : vendas) {
//            if (venda.isFechada() && !clientes.contains(venda.getCliente())) {
//                clientes.add(venda.getCliente());
//            }
//        }
//        clientes.sort(Comparator.comparing(Cliente::nome));
//
//        for (Cliente cliente : clientes) {
//            System.out.println(cliente);
//        }
        
        
        // Utilizando stream.
		vendas.stream()
				.filter(Venda::isFechada)
				.map(Venda::getCliente)
				.distinct()
				.sorted(Comparator.comparing(Cliente::nome))
				.forEach(System.out::println);
    }

}

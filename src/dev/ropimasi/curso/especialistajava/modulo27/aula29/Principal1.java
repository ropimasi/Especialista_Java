package dev.ropimasi.curso.especialistajava.modulo27.aula29;

import dev.ropimasi.curso.especialistajava.modulo27.aula29.comercial.ServicoDeVenda;
import dev.ropimasi.curso.especialistajava.modulo27.aula29.comercial.Venda;

import java.util.List;

public class Principal1 {

    public static void main(String[] args) {
        var servicoDeVenda = new ServicoDeVenda();
        List<Venda> vendas = servicoDeVenda.obterTodas();

//        for (Venda venda : vendas) {
//            if (venda.isFechada()) {
//                System.out.println(venda);
//            }
//        }
        
        // usando stream.
		vendas.stream()
				.filter(Venda::isFechada)
				.forEach(System.out::println);
    }

}

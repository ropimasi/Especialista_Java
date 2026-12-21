package dev.ropimasi.curso.especialistajava.modulo27.aula29;

import dev.ropimasi.curso.especialistajava.modulo27.aula29.comercial.ServicoDeVenda;
import dev.ropimasi.curso.especialistajava.modulo27.aula29.comercial.Venda;

import java.util.List;

public class Principal5 {

    public static void main(String[] args) {
        var servicoDeVenda = new ServicoDeVenda();
        List<Venda> vendas = servicoDeVenda.obterTodas();

//        int quantidadeItensVendidos = 0;
//        for (Venda venda : vendas) {
//            if (venda.isFechada()) {
//                for (Venda.Item item : venda.getItens()) {
//                    quantidadeItensVendidos += item.quantidade();
//                }
//            }
//        }
//
//        System.out.println(quantidadeItensVendidos);
        
        
        // Utilizando stream.
        int quantidadeItensVendidosStream = vendas.stream()
        		.filter(Venda::isFechada)
        		.flatMap(venda -> venda.getItens().stream())
        		.mapToInt(Venda.Item::quantidade)
        		.sum();
        
        System.out.println(quantidadeItensVendidosStream);
    }

}

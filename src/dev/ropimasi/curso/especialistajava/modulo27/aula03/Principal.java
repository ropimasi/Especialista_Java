package dev.ropimasi.curso.especialistajava.modulo27.aula03;

import dev.ropimasi.curso.especialistajava.modulo27.aula03.estoque.CadastroProduto;
import dev.ropimasi.curso.especialistajava.modulo27.aula03.estoque.Produto;

import java.util.List;
import java.util.stream.Stream;

public class Principal {

    public static void main(String[] args) {
        var cadastroProduto = new CadastroProduto();
        List<Produto> produtos = cadastroProduto.obterTodos();

        Stream<Produto> stream = produtos.stream();

        Stream<Produto> streamComEstoque = stream
        		.filter(Produto::temEstoque);
        
        Stream<Produto> streamComEstoqueInativo = streamComEstoque
        		.filter(Produto::isInativo);
        
        streamComEstoqueInativo.forEach(produto -> {
        	produto.ativar();
        	System.out.println(produto);
        });
    }

}

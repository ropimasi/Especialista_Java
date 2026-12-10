package dev.ropimasi.curso.especialistajava.modulo27.aula05;

import java.util.List;
import dev.ropimasi.curso.especialistajava.modulo27.aula05.estoque.CadastroProduto;
import dev.ropimasi.curso.especialistajava.modulo27.aula05.estoque.Produto;

public class Principal {

    public static void main(String[] args) {
        var cadastroProduto = new CadastroProduto();
        List<Produto> produtos = cadastroProduto.obterTodos();

        produtos.stream()
        		.filter(Produto::temEstoque)
        		.filter(Produto::isInativo)
        		.peek(p -> p.setNome(p.getNome().toUpperCase()))
        		.forEach(p -> {
        			System.out.println("Ativando " + p);
        			p.ativar();
        		});
        
        
    }

}

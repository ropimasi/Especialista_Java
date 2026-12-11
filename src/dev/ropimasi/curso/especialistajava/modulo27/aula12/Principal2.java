package dev.ropimasi.curso.especialistajava.modulo27.aula12;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import dev.ropimasi.curso.especialistajava.modulo27.aula12.estoque.Produto;
import dev.ropimasi.curso.especialistajava.modulo27.aula12.estoque.CadastroProduto;
import dev.ropimasi.curso.especialistajava.modulo27.aula12.estoque.Categoria;

public class Principal2 {

    public static void main(String[] args) {
        var cadastroProduto = new CadastroProduto();
        List<Produto> produtos = cadastroProduto.obterTodos();

        Set<Categoria> categorias = new HashSet<>();
        for (Produto produto : produtos) {
            if (produto.temEstoque()) {
                categorias.addAll(produto.getCategorias());
            }
        }

        for (Categoria categoria : categorias) {
            System.out.println(categoria);
        }
    }

}

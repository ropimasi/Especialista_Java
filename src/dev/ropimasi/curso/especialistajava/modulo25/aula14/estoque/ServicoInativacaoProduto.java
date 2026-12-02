package dev.ropimasi.curso.especialistajava.modulo25.aula14.estoque;

public class ServicoInativacaoProduto {

    public void processar(Produto produto) {
        System.out.println("Inativando " + produto.getNome());
        produto.inativar();
    }

}
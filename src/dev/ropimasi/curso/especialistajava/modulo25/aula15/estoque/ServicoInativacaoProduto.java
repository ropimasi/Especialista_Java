package dev.ropimasi.curso.especialistajava.modulo25.aula15.estoque;

public class ServicoInativacaoProduto {

    public static void processar(Produto produto) {
        System.out.println("Inativando " + produto.getNome());
        produto.inativar();
    }

}
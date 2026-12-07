package dev.ropimasi.curso.especialistajava.modulo26.aula09.ciaaerea;

import java.util.Objects;
import java.util.Optional;

public class Reserva {

    private final String codigo;
    private final Voo voo;
    private final Passageiro passageiro;
    private int quantidadeBagagens;

    public Reserva(String codigo, Voo voo, String nomePassageiro) {
        Objects.requireNonNull(codigo);
        Objects.requireNonNull(voo);
        Objects.requireNonNull(nomePassageiro);
        this.codigo = codigo;
        this.voo = voo;
        this.passageiro = new Passageiro(nomePassageiro);
    }

    public String getCodigo() {
        return codigo;
    }

    public Voo getVoo() {
        return voo;
    }

    /* Fazer este método retornar um optional de passageiro só para simular um problema no
     * dominio para implantar a solução do .flatMap(). */
    public Optional<Passageiro> getPassageiro() {
        return Optional.of(passageiro);
    }

    public String getNomePassageiro() {
        return passageiro.getNome();
    }

    public int getQuantidadeBagagens() {
        return quantidadeBagagens;
    }

    public void adicionarBagagens(int quantidade) {
        this.quantidadeBagagens += quantidade;
    }

    @Override
    public String toString() {
        return "Reserva{" +
                "codigo=" + codigo +
                ", voo=" + voo.codigo() + "(" + voo.origem() + "-" + voo.destino() + ")" +
                ", passageiro=" + getNomePassageiro() +
                ", quantidadeBagagens=" + quantidadeBagagens +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Reserva reserva = (Reserva) o;
        return codigo.equals(reserva.codigo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codigo);
    }

}
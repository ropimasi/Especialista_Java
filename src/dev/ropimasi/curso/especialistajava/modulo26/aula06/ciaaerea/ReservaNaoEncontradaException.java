package dev.ropimasi.curso.especialistajava.modulo26.aula06.ciaaerea;

public class ReservaNaoEncontradaException extends RuntimeException {

    public ReservaNaoEncontradaException() {
    }

    public ReservaNaoEncontradaException(String message) {
        super(message);
    }

}

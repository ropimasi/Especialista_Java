package dev.ropimasi.curso.especialistajava.modulo26.aula05;

import dev.ropimasi.curso.especialistajava.modulo26.aula05.ciaaerea.Reserva;
import dev.ropimasi.curso.especialistajava.modulo26.aula05.ciaaerea.ServicoDeBagagem;
import dev.ropimasi.curso.especialistajava.modulo26.aula05.ciaaerea.ServicoDeReserva;
import dev.ropimasi.curso.especialistajava.modulo26.aula05.ciaaerea.Voo;

public class Principal {

    public static void main(String[] args) {
        var servicoDeReserva = new ServicoDeReserva();
        var servicoDeBagagem = new ServicoDeBagagem(servicoDeReserva);
        var voo = new Voo("G31333", "UDI", "GRU");

        servicoDeReserva.adicionar(new Reserva("28A888", voo, "João da Silva"));
        servicoDeReserva.adicionar(new Reserva("28B111", voo, "Maria da Silva"));
        servicoDeReserva.adicionar(new Reserva("74F877", voo, "Sebastião Coelho"));

        servicoDeBagagem.contratar("28A888", 2);
        servicoDeReserva.getReservas().forEach(System.out::println);
        
        Reserva reserva1 = servicoDeReserva.buscar("28Axxx").orElse(null);
        System.out.println(reserva1);
        
        Reserva reserva2 = servicoDeReserva.buscar("28Axxx").orElse(
        		new Reserva("000000",
        				new Voo("0000", "XXX", "XXX"),
        				"Reserva não encontrada"));
        System.out.println(reserva2);
        
        Reserva reserva3 = servicoDeReserva.buscar("28Axxx")
        		.orElseGet(() -> new Reserva("000000", new Voo("0000", "XXX", "XXX"), "Reserva não encontrada"));
        System.out.println(reserva3);
        
        Reserva reserva4 = servicoDeReserva.buscar("28Axxx",
        		() -> new Reserva("000000", new Voo("0000", "XXX", "XXX"), "Reserva não encontrada"));
        System.out.println(reserva4);
        
        
        
    }

}

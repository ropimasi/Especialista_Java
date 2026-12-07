package dev.ropimasi.curso.especialistajava.modulo26.aula08;

import dev.ropimasi.curso.especialistajava.modulo26.aula08.ciaaerea.ServicoDeBagagem;
import dev.ropimasi.curso.especialistajava.modulo26.aula08.ciaaerea.Passageiro;
import dev.ropimasi.curso.especialistajava.modulo26.aula08.ciaaerea.Reserva;
import dev.ropimasi.curso.especialistajava.modulo26.aula08.ciaaerea.ServicoDeReserva;
import dev.ropimasi.curso.especialistajava.modulo26.aula08.ciaaerea.Voo;

public class Principal {

    public static void main(String[] args) {
        var servicoDeReserva = new ServicoDeReserva();
        var servicodeBagagem = new ServicoDeBagagem(servicoDeReserva);
        var voo = new Voo("G31333", "UDI", "GRU");

        servicoDeReserva.adicionar(new Reserva("28A888", voo, "João da Silva"));
        servicoDeReserva.adicionar(new Reserva("28B111", voo, "Maria da Silva"));
        servicoDeReserva.adicionar(new Reserva("74F877", voo, "Sebastião Coelho"));

        servicodeBagagem.contratar("28A888", 1);

        Passageiro passageiro = servicoDeReserva.buscar("28A888")
        		.filter(r -> r.getQuantidadeBagagens() > 0)
//        		.map(r -> r.getPassageiro())
        		.map(Reserva::getPassageiro)
        		.orElseThrow(RuntimeException::new);
      
        System.out.println(passageiro);
        
        
//        Reserva reserva = servicoDeReserva.buscar("28A888")
//        		.filter(r -> r.getQuantidadeBagagens() > 0)
//        		.orElseThrow(RuntimeException::new);
//        
//        Passageiro passageiro = reserva.getPassageiro(); // Atenção à regra de negócio: pode retornar null.
//        System.out.println(reserva);
//        System.out.println(passageiro);
        
    }

}

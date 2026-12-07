package dev.ropimasi.curso.especialistajava.modulo26.aula09;

import dev.ropimasi.curso.especialistajava.modulo26.aula09.ciaaerea.ServicoDeBagagem;
import java.util.Optional;
import dev.ropimasi.curso.especialistajava.modulo26.aula09.ciaaerea.Passageiro;
import dev.ropimasi.curso.especialistajava.modulo26.aula09.ciaaerea.Reserva;
import dev.ropimasi.curso.especialistajava.modulo26.aula09.ciaaerea.ServicoDeReserva;
import dev.ropimasi.curso.especialistajava.modulo26.aula09.ciaaerea.Voo;

public class Principal {

    public static void main(String[] args) {
        var servicoDeReserva = new ServicoDeReserva();
        var servicodeBagagem = new ServicoDeBagagem(servicoDeReserva);
        var voo = new Voo("G31333", "UDI", "GRU");

        servicoDeReserva.adicionar(new Reserva("28A888", voo, "João da Silva"));
        servicoDeReserva.adicionar(new Reserva("28B111", voo, "Maria da Silva"));
        servicoDeReserva.adicionar(new Reserva("74F877", voo, "Sebastião Coelho"));

        servicodeBagagem.contratar("28A888", 1);

//      Optional<Optional<Passageiro>> passageiro = servicoDeReserva.buscar("28A888")
//      		.filter(r -> r.getQuantidadeBagagens() > 0)
//      		.map(Reserva::getPassageiro);
//      		//.orElseThrow(RuntimeException::new);

//      Optional<Passageiro> passageiro = servicoDeReserva.buscar("28A888")
//      		.filter(r -> r.getQuantidadeBagagens() > 0)
//      		.map(Reserva::getPassageiro);
//      		.orElseThrow(RuntimeException::new);
        
        Passageiro passageiro = servicoDeReserva.buscar("28A888")
        		.filter(r -> r.getQuantidadeBagagens() > 0)
        		.flatMap(Reserva::getPassageiro)
        		.orElseThrow(RuntimeException::new);
        
        System.out.println(passageiro);
        
        
    }

}

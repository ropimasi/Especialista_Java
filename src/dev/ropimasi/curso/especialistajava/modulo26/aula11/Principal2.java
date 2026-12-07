package dev.ropimasi.curso.especialistajava.modulo26.aula11;

import java.util.Optional;
import dev.ropimasi.curso.especialistajava.modulo26.aula11.ciaaerea.Passageiro;
import dev.ropimasi.curso.especialistajava.modulo26.aula11.ciaaerea.Reserva;
import dev.ropimasi.curso.especialistajava.modulo26.aula11.ciaaerea.ServicoDeBagagem;
import dev.ropimasi.curso.especialistajava.modulo26.aula11.ciaaerea.ServicoDeReserva;
import dev.ropimasi.curso.especialistajava.modulo26.aula11.ciaaerea.Voo;

public class Principal2 {

    public static void main(String[] args) {
        var servicoDeReserva = new ServicoDeReserva();
        var servicodeBagagem = new ServicoDeBagagem(servicoDeReserva);
        var voo = new Voo("G31333", "UDI", "GRU");

        servicoDeReserva.adicionar(new Reserva("28A888", voo, "João da Silva"));
        servicoDeReserva.adicionar(new Reserva("28B111", voo, "Maria da Silva"));
        servicoDeReserva.adicionar(new Reserva("74F877", voo, "Sebastião Coelho"));

        servicodeBagagem.contratar("28A888", 1);

		Reserva reserva = servicoDeReserva.buscar("28A888")
				.filter(r -> r.getQuantidadeBagagens() > 0)
				.orElseThrow(RuntimeException::new);

		System.out.println(reserva);
		
		/* Hipóstese em que temos uma variável (objeto) que esteja nulo e não sabemos.
		 * É possível verificar se é nula usando API do Optional, mas é má prática.
		 * Deve-se comparar objeto != null. */
		Passageiro passageiro = null;
		
		if (Optional.ofNullable(passageiro).isPresent()) {
			System.out.println(passageiro);			
		}
		
		if (passageiro != null) {
			System.out.println(passageiro);
		}
        
        
    }

}

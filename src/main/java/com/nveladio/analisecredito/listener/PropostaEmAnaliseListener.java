package com.nveladio.analisecredito.listener;

import com.nveladio.analisecredito.domain.Proposta;
import com.nveladio.analisecredito.service.AnaliseCreditoService;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class PropostaEmAnaliseListener {

    private final AnaliseCreditoService analiseCreditoService;

    @RabbitListener(queues = "${rabbitmq.queue.proposta.pendente}")
    public void propostaEmAnalise(Proposta proposta) {
       analiseCreditoService.analisar(proposta);
    }

}

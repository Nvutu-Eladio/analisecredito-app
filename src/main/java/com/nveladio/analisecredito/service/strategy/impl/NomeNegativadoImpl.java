package com.nveladio.analisecredito.service.strategy.impl;

import com.nveladio.analisecredito.Constantes.MensagemConstante;
import com.nveladio.analisecredito.domain.Proposta;
import com.nveladio.analisecredito.exceptions.StrategyException;
import com.nveladio.analisecredito.service.strategy.CalculoPonto;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.Random;

@Order(1)
@Component
public class NomeNegativadoImpl implements CalculoPonto {

    @Override
    public int calcular(Proposta proposta) {
        if (nomeNegativado()) {
            throw new StrategyException(String.format(MensagemConstante.CLIENTE_NEGATIVADO, proposta.getNome()));
        }

        return 100;
    }

    private boolean nomeNegativado() {
        return new Random().nextBoolean();
    }

}

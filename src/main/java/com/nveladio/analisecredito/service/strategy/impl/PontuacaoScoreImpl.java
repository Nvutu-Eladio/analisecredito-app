package com.nveladio.analisecredito.service.strategy.impl;

import com.nveladio.analisecredito.Constantes.MensagemConstante;
import com.nveladio.analisecredito.domain.Proposta;
import com.nveladio.analisecredito.exceptions.StrategyException;
import com.nveladio.analisecredito.service.strategy.CalculoPonto;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.Random;

@Order(2)
@Component
public class PontuacaoScoreImpl implements CalculoPonto {

    @Override
    public int calcular(Proposta proposta) {

        int score = score();

        if (score < 200) {
            throw new StrategyException(String.format(MensagemConstante.PONTUACAO_SERASA_BAIXA, proposta.getNome()));
        } else if (score <= 400) {
            return 150;
        } else if (score <= 600) {
            return 180;
        } else {
            return 200;
        }

    }

    private int score() {
        return new Random().nextInt(0, 1000);
    }
}

package com.nveladio.analisecredito.service.strategy.impl;

import com.nveladio.analisecredito.domain.Proposta;
import com.nveladio.analisecredito.service.strategy.CalculoPonto;

public class RendaMaiorValorSolicitado implements CalculoPonto {
    @Override
    public int calcular(Proposta proposta) {
        return rendaMaiorValorSolicitado(proposta) ? 100 : 0;
    }

    private boolean rendaMaiorValorSolicitado(Proposta proposta) {
        return proposta.getRenda() > Double.parseDouble(proposta.getValorSolicitadoFmt());
    }

}

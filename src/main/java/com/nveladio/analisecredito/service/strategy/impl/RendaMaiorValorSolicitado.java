package com.nveladio.analisecredito.service.strategy.impl;

import com.nveladio.analisecredito.domain.Proposta;
import com.nveladio.analisecredito.service.strategy.CalculoPonto;
import org.springframework.stereotype.Component;

import java.text.NumberFormat;
import java.text.ParseException;
import java.util.Locale;

@Component
public class RendaMaiorValorSolicitado implements CalculoPonto {

    @Override
    public int calcular(Proposta proposta) {
        return rendaMaiorValorSolicitado(proposta) ? 100 : 0;
    }

    private boolean rendaMaiorValorSolicitado(Proposta proposta) {
        try {
            NumberFormat formato = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));
            double valorSolicitado = formato.parse(proposta.getValorSolicitadoFmt()).doubleValue();
            return proposta.getRenda() > valorSolicitado;
        } catch (ParseException e) {
            throw new RuntimeException("Valor solicitado inválido: " + proposta.getValorSolicitadoFmt(), e);
        }
    }

}

package Trabalho.models;

import java.io.Serial;
import java.io.Serializable;

public abstract class Financiamento implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    protected final double _valorImovel;
    protected final int _prazoFinanciamento;
    protected final double _taxaJurosAnual;

    public Financiamento(double valorImovel, int prazoFinanciamento, double taxaJurosAnual) {
        _valorImovel = valorImovel;
        _prazoFinanciamento = prazoFinanciamento;
        _taxaJurosAnual = taxaJurosAnual;
    }

    public final double ValorImovel() {
        return _valorImovel;
    }

    public final int PrazoFinanciamento() {
        return _prazoFinanciamento;
    }

    public final double TaxaJurosAnual() {
        return _taxaJurosAnual;
    }

    public abstract double pagamentoMensal();

    public abstract double pagamentoTotal();

    public abstract void imprimirDados();
}

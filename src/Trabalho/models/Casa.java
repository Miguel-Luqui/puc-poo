package Trabalho.models;

import Trabalho.util.DescontoMaiorDoQueJurosException;

public class Casa extends Financiamento {

    public Casa(double valorImovel, int prazoFinanciamento, double taxaJurosAnual,
                double areaConstruida, double tamanhoTerreno, double desconto) throws DescontoMaiorDoQueJurosException {
        super(valorImovel, prazoFinanciamento, taxaJurosAnual);
        _areaConstruida = areaConstruida;
        _tamanhoTerreno = tamanhoTerreno;
        _desconto = desconto;

        if(desconto > taxaJurosAnual) {
            throw new DescontoMaiorDoQueJurosException();
        }
    }

    private static final double taxaBanco = 80;

    private final double _areaConstruida;

    private final double _tamanhoTerreno;

    private final double _desconto;

    @Override
    public double pagamentoMensal() {

        double pm;
        pm = (ValorImovel() / (PrazoFinanciamento() * 12)) * (1 + ((TaxaJurosAnual() - _desconto) / 12));
        return pm + taxaBanco;

    }

    @Override
    public double pagamentoTotal() {
        return pagamentoMensal() * (PrazoFinanciamento() * 12);
    }

    @Override
    public void imprimirDados() {
        System.out.println(this);
    }

    @Override
    public String toString() {

        return String.format("Valor do Imóvel = R$%.2f", ValorImovel()) +
                String.format("\nPagamento Mensal = R$%.2f", pagamentoMensal()) +
                String.format("\nPagamento Total = R$%.2f", pagamentoTotal()) +
                String.format("\nTamanho da area construída = %.1fm²", _areaConstruida) +
                String.format("\nTamanho do terreno = %.1fm²\n", _tamanhoTerreno);
        
    }

}

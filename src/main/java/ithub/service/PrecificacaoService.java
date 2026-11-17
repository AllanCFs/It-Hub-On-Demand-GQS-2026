package ithub.service;

public class PrecificacaoService {

    private static final double DESCONTO_SEMANAL = 0.10; // 10% para >= 7 dias
    private static final double DESCONTO_MENSAL = 0.20;  // 20% para >= 30 dias
    private static final double TAXA_KM_EXCEDENTE = 2.50;
    private static final double RAIO_ISENTO_FRETE_KM = 5.0;

    public double calcularValorDiarias(double valorDiariaBase, int dias) {
        if (valorDiariaBase <= 0) {
            throw new IllegalArgumentException("O valor da diária deve ser maior que zero.");
        }
        if (dias <= 0) {
            throw new IllegalArgumentException("A quantidade de dias deve ser no mínimo 1.");
        }

        double bruto = valorDiariaBase * dias;
        if (dias >= 30) {
            return arredondar(bruto * (1.0 - DESCONTO_MENSAL));
        } else if (dias >= 7) {
            return arredondar(bruto * (1.0 - DESCONTO_SEMANAL));
        }
        return arredondar(bruto);
    }

    public double calcularTaxaEntrega(double distanciaKm, boolean entregaUrgente) {
        if (distanciaKm < 0) {
            throw new IllegalArgumentException("A distância não pode ser negativa.");
        }
        double frete = 0.0;
        if (distanciaKm > RAIO_ISENTO_FRETE_KM) {
            frete = (distanciaKm - RAIO_ISENTO_FRETE_KM) * TAXA_KM_EXCEDENTE;
        }
        if (entregaUrgente) {
            frete += 25.0; // Taxa fixa de urgência On-Demand
        }
        return arredondar(frete);
    }

    public double calcularValorTotalLocacao(double valorDiariaBase, int dias, double distanciaKm, boolean entregaUrgente) {
        return arredondar(calcularValorDiarias(valorDiariaBase, dias) + calcularTaxaEntrega(distanciaKm, entregaUrgente));
    }

    private double arredondar(double valor) {
        return Math.round(valor * 100.0) / 100.0;
    }
}
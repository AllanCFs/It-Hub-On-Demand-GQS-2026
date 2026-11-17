package ithub.infra;

public class PagamentoSplitAdapter {
    private static final double TAXA_PLATAFORMA = 0.15;

    public ResultadoSplit processarPagamentoComSplit(double valorTotal) {
        if (valorTotal <= 0) {
            throw new IllegalArgumentException("O valor do pagamento deve ser maior que zero.");
        }

        double taxaPlataforma = arredondar(valorTotal * TAXA_PLATAFORMA);
        double valorRepasseLocador = arredondar(valorTotal - taxaPlataforma);
        return new ResultadoSplit(valorTotal, valorRepasseLocador, taxaPlataforma);
    }

    private double arredondar(double valor) {
        return Math.round(valor * 100.0) / 100.0;
    }

    public static class ResultadoSplit {
        private final double valorTotal;
        private final double repasseLocador;
        private final double taxaPlataforma;

        public ResultadoSplit(double valorTotal, double repasseLocador, double taxaPlataforma) {
            this.valorTotal = valorTotal;
            this.repasseLocador = repasseLocador;
            this.taxaPlataforma = taxaPlataforma;
        }

        public double getValorTotal() {
            return valorTotal;
        }

        public double getRepasseLocador() {
            return repasseLocador;
        }

        public double getTaxaPlataforma() {
            return taxaPlataforma;
        }
    }
}
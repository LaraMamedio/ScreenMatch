package br.com.alura.screenmatch.operacoes;
import br.com.alura.screenmatch.modelos.Titulos;

public class CalculadoraDeTempo {
    private int tempoTotal = 0;

    public void setTempoTotal(int tempoTotal) {
        this.tempoTotal = tempoTotal;
    }

    public int getTempoTotal() {
        return tempoTotal;
    }

    public void inclui(Titulos titulo) {
        tempoTotal += titulo.getTempoDeDuracao();
    }
}

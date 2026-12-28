package br.com.alura.screenmatch.modelos;

public class Serie extends Titulos {
    private int temporadas;
    private int episodiosPorTemporada;
    private boolean ativo;
    private int minutoPorEpisodio;

    public void setTemporadas(int temporadas) {
        this.temporadas = temporadas;
    }

    public void setEpisodiosPorTemporada(int episodiosPorTemporada) {
        this.episodiosPorTemporada = episodiosPorTemporada;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    public void setMinutoPorEpisodio(int minutoPorEpisodio) {
        this.minutoPorEpisodio = minutoPorEpisodio;
    }

    public int getTemporadas() {
        return temporadas;
    }

    public int getEpisodiosPorTemporada() {
        return episodiosPorTemporada;
    }

    public boolean getAtivo() {
        return ativo;
    }

    public int getMinutoPorEpisodio() {
        return minutoPorEpisodio;
    }

    @Override
    public int getTempoDeDuracao() {
        return temporadas * episodiosPorTemporada * minutoPorEpisodio;
    }
}

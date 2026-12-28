package br.com.alura.screenmatch.modelos;

public class Titulos {
    private String nome;
    private int anoDeLancamento;
    private String sinopse;
    private boolean incluidoNoPlano;
    private int tempoDeDuracao;
    private double somaDasAvalicoes;
    private int totalDeAvalicoes = 0;

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setAnoDeLancamento(int anoDeLancamento) {
        this.anoDeLancamento = anoDeLancamento;
    }

    public void setSinopse(String sinopse) {
        this.sinopse = sinopse;
    }

    public void setIncluidoNoPlano(boolean incluidoNoPlano) {
        this.incluidoNoPlano = incluidoNoPlano;
    }

    public void setTempoDeDuracao(int tempoDeDuracao) {
        this.tempoDeDuracao = tempoDeDuracao;
    }

    public int getTempoDeDuracao() {
        return tempoDeDuracao;
    }

    public void calculaMediaAvalicoes(double nota) {
        somaDasAvalicoes += nota;
        totalDeAvalicoes++;
    }

    public double getTotalDeAvalicoes() {
        return somaDasAvalicoes / totalDeAvalicoes;
    }

    public void exibeFichaTecnica() {
        System.out.println("Nome do titulo: " + nome);
        System.out.println("Ano de lançamento: " + anoDeLancamento);
        System.out.println("Sinopse: " + sinopse);
        System.out.println("Tempo de duaração total de " + getTempoDeDuracao() + " minutos");
        if (incluidoNoPlano) {
            System.out.println("Esse filme está incluido no plano");
        }
        else {
            System.out.println("Esse filme não está incluido no plano");
        }
    }

}

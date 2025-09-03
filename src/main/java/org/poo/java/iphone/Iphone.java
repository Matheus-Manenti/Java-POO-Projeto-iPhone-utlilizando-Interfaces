package org.poo.java.iphone;

public class Iphone implements ReprodutorMusical, AparelhoTelefonico, NavegadorInternet {

    private String musicaAtual;
    private boolean tocando = false;
    private int volume = 50;

    @Override
    public void tocar() {
        if (musicaAtual == null) {
            System.out.println(("Nenhuma música selecionada."));
            return;
        }

        tocando = true;
        System.out.println("▶ Tocando: " + musicaAtual + " | Volume: " + volume);
    }

    @Override
    public void pausar() {
        if (!tocando) {
            System.out.println(("Música já pausada."));
            return;
        }

        tocando = false;
        System.out.println("⏸ Pausado: " + musicaAtual);
    }

    @Override
    public void selecionarMusica(String titulo) {
        this.musicaAtual = titulo;
        System.out.println("♪ Música selecionada: " + musicaAtual);
    }

    @Override
    public void ligar(String numero) {
        System.out.println("📱 Ligando para o número: " + numero + "...");
    }

    @Override
    public void atender() {
        System.out.println("📞 Atendendo a chamada...");
    }

    @Override
    public void iniciarCorreioVoz() {
        System.out.println("📬 Iniciando correio de voz...");
    }

    @Override
    public void exibirPagina(String url) {
        System.out.println("🌐 Navegando para: " + url);
    }

    @Override
    public void adicionarNovaAba() {
        System.out.println("➕ Nova aba adicionada.");
    }

    @Override
    public void atualizarPagina() {
        System.out.println("🔄 Página atualizada.");
    }
}

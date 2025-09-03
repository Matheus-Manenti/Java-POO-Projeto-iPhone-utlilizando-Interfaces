package org.poo.java;

import org.poo.java.iphone.Iphone;

public class App {
    public static void main(String[] args) {

        Iphone iphone = new Iphone();

        System.out.println("--- Testando Reprodutor Musical ---");
        iphone.selecionarMusica("Imagine - Jonh Lennon");
        iphone.tocar();
        iphone.pausar();

        System.out.println("\n--- Testando Aparelho Telefônico ---");
        iphone.ligar("27 99971-1123");
        iphone.atender();
        iphone.iniciarCorreioVoz();

        System.out.println("\n--- Testando Navegador de Internet ---");
        iphone.exibirPagina("https://www.apple.com/br/iphone");
        iphone.adicionarNovaAba();
        iphone.exibirPagina("https://www.google.com");
        iphone.atualizarPagina();
    }
}
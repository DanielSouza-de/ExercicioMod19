package br.com.dsouza.anotacao;

import java.lang.reflect.Field;

public class App {

    public static void main(String[] args) {

        Class<?> tipo = ClasseComAnotacao.class;

        imprimirAnotacaoDaClasse(tipo);
        System.out.println("------------------------------------------");
        imprimirAnotacaoDoCampo(tipo, "nome");
    }

    private static void imprimirAnotacaoDaClasse(Class<?> tipo) {

        PrimeiraAnotacao anotacao = tipo.getAnnotation(PrimeiraAnotacao.class);

        if (anotacao == null) {
            System.out.println("A classe não possui @PrimeiraAnotacao.");
            return;
        }

        System.out.println("Nome da Tabela: " + anotacao.value());
    }

    private static void imprimirAnotacaoDoCampo(Class<?> tipo, String nomeCampo) {

        try {
            Field campo = tipo.getDeclaredField(nomeCampo);

            PrimeiraAnotacao anotacao = campo.getAnnotation(PrimeiraAnotacao.class);

            if (anotacao == null) {
                System.out.println("O campo '" + nomeCampo + "' não possui @PrimeiraAnotacao.");
                return;
            }

            System.out.println("Campo '" + nomeCampo + "': " + anotacao.value());

        } catch (NoSuchFieldException e) {
            System.out.println("Campo '" + nomeCampo + "' não encontrado.");
        }
    }
}

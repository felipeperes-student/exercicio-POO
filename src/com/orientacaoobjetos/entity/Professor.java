package com.orientacaoobjetos.entity;

public class Professor {

    public String escola;
    public String nome;
    public String materia;
    public int idade;
    public static int quantidadeProfessores;

    public void lecionarMateria(){

        System.out.println(
                "O professor %s está dando aula de %s na escola %s."
                .formatted(nome, materia, escola));

    }
    public void finalizarMateria(){

        System.out.println(
                "O professor %s finalizou a matéria de %s na escola %s."
                        .formatted(nome, materia, escola));

    }
    public static void adicionarProfessor(){
        quantidadeProfessores = quantidadeProfessores + 1;
    }
    public static void removerProfessor(){
        quantidadeProfessores = quantidadeProfessores - 1;
    }

    //toString
    @Override
    public String toString() {
        return "Nome: %s\nIdade: %d\nEscola: %s\nMatéria: %s\n".formatted(nome, idade, escola, materia);
    }
}

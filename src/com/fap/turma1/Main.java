package com.fap.turma1;

public class Main {
    public static void main(String[] args) {

        CadastroAluno aluno1 = new CadastroAluno();
        aluno1.nome = "Kat";
        aluno1.email = "kat.com";
        aluno1.idade = 24;

        CadastroAluno aluno2 = new CadastroAluno();
        aluno2.nome= "Guilherme";
        aluno2.email= "Gui159.com";
        aluno2.idade= 26;

        aluno1.listarInformacoesAluno();
        aluno2.listarInformacoesAluno();
    }
}

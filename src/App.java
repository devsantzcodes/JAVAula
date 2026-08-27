import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        
        Scanner entrada = new Scanner(System.in);
        
        System.out.println ("Digite o nome do aluno: ");
        String nome = entrada.nextLine();

        System.out.println ("Digite o peso do aluno: ");
        float peso = entrada.nextFloat();

        System.out.println ("Digite a altura do alunos: ");
        float altura = entrada.nextFloat();

        Aluno aluno = new Aluno();

        aluno.nome = nome;
        aluno.peso = peso;
        aluno.altura = altura;

        System.out.println("--- DADOS DOS ALUNOS ---");
        aluno.imprimirDados();

        entrada.close();
    }
}

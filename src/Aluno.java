public class Aluno {

    // Atributos (caracteristicas)

    String nome;
    float peso;
    float altura;

    //Método (Habilidades)

    public float calcularIMC() {
        return peso / (altura * altura);
    
    }

    public void imprimirDados() {
        System.out.println("Nome: " + nome);
        System.out.println("Peso: " + peso + "kg");
        System.out.println("Altura "+ altura + "m");
        System.out.printf("IMC: %.0f%n " , calcularIMC());
    }
}
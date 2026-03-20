package atividade2;

public class main {
    public static void main(String[] args) {

        contato c1 = new contato();

        c1.setNome("Arthur");
        c1.setTelefone("12345678"); // válido

        System.out.println("Nome: " + c1.getNome());
        System.out.println("Telefone: " + c1.getTelefone());

        c1.setTelefone("123"); // inválido
    }  
}

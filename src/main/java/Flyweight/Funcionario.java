package Flyweight;

public class Funcionario {

    private String nome;
    private Empresa empresa;

    public Funcionario(String nome, Empresa empresa) {
        this.nome = nome;
        this.empresa = empresa;
    }

    public String obterFuncionario() {
        return "Funcionario{" +
                "nome='" + this.nome + '\'' +
                ", empresa='" + empresa.getNome() + '\'' +
                ", cnpj='" + empresa.getCnpj() + '\'' +
                '}';
    }
}

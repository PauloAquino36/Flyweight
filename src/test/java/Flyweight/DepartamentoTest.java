package Flyweight;

import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class DepartamentoTest {

    @Test
    void deveRetornarFuncionarios() {
        Departamento departamento = new Departamento();
        departamento.contratar("Jose", "Tech Solutions", "12.345.678/0001-90");
        departamento.contratar("Maria", "Tech Solutions", "12.345.678/0001-90");
        departamento.contratar("Ana", "Tech Solutions", "12.345.678/0001-90");
        departamento.contratar("Joao", "Digital Services", "98.765.432/0001-10");

        List<String> saida = Arrays.asList(
                "Funcionario{nome='Jose', empresa='Tech Solutions', cnpj='12.345.678/0001-90'}",
                "Funcionario{nome='Maria', empresa='Tech Solutions', cnpj='12.345.678/0001-90'}",
                "Funcionario{nome='Ana', empresa='Tech Solutions', cnpj='12.345.678/0001-90'}",
                "Funcionario{nome='Joao', empresa='Digital Services', cnpj='98.765.432/0001-10'}");

        assertEquals(saida, departamento.obterFuncionarios());
    }

    @Test
    void deveRetornarTotalEmpresas() {
        Departamento departamento = new Departamento();
        departamento.contratar("Jose", "Tech Solutions", "12.345.678/0001-90");
        departamento.contratar("Maria", "Tech Solutions", "12.345.678/0001-90");
        departamento.contratar("Ana", "Tech Solutions", "12.345.678/0001-90");
        departamento.contratar("Joao", "Digital Services", "98.765.432/0001-10");

        assertEquals(2, EmpresaFactory.getTotalEmpresas());
    }

}
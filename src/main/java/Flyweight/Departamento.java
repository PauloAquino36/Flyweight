package Flyweight;

import java.util.ArrayList;
import java.util.List;

public class Departamento {

    private List<Funcionario> funcionarios = new ArrayList<>();

    public void contratar(String nomeFuncionario, String nomeEmpresa, String cnpj) {
        Empresa empresa = EmpresaFactory.getEmpresa(nomeEmpresa, cnpj);
        Funcionario funcionario = new Funcionario(nomeFuncionario, empresa);
        funcionarios.add(funcionario);
    }

    public List<String> obterFuncionarios() {
        List<String> saida = new ArrayList<String>();
        for (Funcionario funcionario : this.funcionarios) {
            saida.add(funcionario.obterFuncionario());
        }
        return saida;
    }


}

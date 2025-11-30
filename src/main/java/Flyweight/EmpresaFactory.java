package Flyweight;

import java.util.HashMap;
import java.util.Map;

public class EmpresaFactory {
    private static Map<String, Empresa> empresas = new HashMap<>();

    public static Empresa getEmpresa(String nome, String cnpj) {
        Empresa empresa = empresas.get(nome);
        if (empresa == null) {
            empresa = new Empresa(nome, cnpj);
            empresas.put(nome, empresa);
        }
        return empresa;
    }

    public static int getTotalEmpresas() {
        return empresas.size();
    }

}

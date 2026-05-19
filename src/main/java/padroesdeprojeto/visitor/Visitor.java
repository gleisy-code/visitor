/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package padroesdeprojeto.visitor;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author gleisy
 */
public class Visitor {

    public static void main(String[] args) {
        // 1. Criando a coleção de setores da empresa
        List<Setor> setoresEmpresa = new ArrayList<>();
        
        setoresEmpresa.add(new Armazem("Carlos Silva", 15, true));
        setoresEmpresa.add(new Administrativo(45, 38));
        setoresEmpresa.add(new Frota(12, 2));
        setoresEmpresa.add(new Producao("Alto", 620));

        // 2. Criando os visitantes (as operações)
        VisitanteSetor inspecaoSeguranca = new InspecaoSeguranca();
        VisitanteSetor avaliacaoLimpeza = new AvaliacaoLimpeza();

        // 3. Executando a Primeira Rodada: Inspeção de Segurança
        System.out.println("==================================================");
        System.out.println(" INICIANDO DA RODADA DE INSPEÇÕES DE SEGURANÇA     ");
        System.out.println("==================================================\n");
        
        for (Setor setor : setoresEmpresa) {
            setor.accept(inspecaoSeguranca);
        }

        // 4. Executando a Segunda Rodada: Avaliação de Limpeza
        System.out.println("==================================================");
        System.out.println(" INICIANDO A AVALIAÇÃO DE LIMPEZA DOS SETORES     ");
        System.out.println("==================================================\n");
        
        for (Setor setor : setoresEmpresa) {
            setor.accept(avaliacaoLimpeza);
        }
    }
}
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package padroesdeprojeto.visitor;

/**
 *
 * @author gleisy
 */
// InspecaoSeguranca.java
public class InspecaoSeguranca implements VisitanteSetor {
    
    @Override
    public void visitar(Armazem armazem) {
        System.out.println("[INSPEÇÃO DE SEGURANÇA] - Armazém");
        System.out.println("-> Responsável: " + armazem.getResponsavel());
        if (armazem.isPossuiProdutosInflamaveis()) {
            System.out.println("-> ALERTA: Setor contém inflamáveis. Verificar validade dos extintores de incêndio.");
        } else {
            System.out.println("-> Risco padrão. Equipamentos vistoriados: " + armazem.getQuantidadeEquipamentos());
        }
        System.out.println();
    }

    @Override
    public void visitar(Administrativo administrativo) {
        System.out.println("[INSPEÇÃO DE SEGURANÇA] - Administrativo");
        System.out.println("-> Avaliando ergonomia para " + administrativo.getQuantidadeColaboradores() + " colaboradores.");
        System.out.println("-> Risco elétrico: Baixo. Computadores ativos: " + administrativo.getComputadoresLigados());
        System.out.println();
    }

    @Override
    public void visitar(Frota frota) {
        System.out.println("[INSPEÇÃO DE SEGURANÇA] - Frota");
        if (frota.getVeiculosComManutencaoVencida() > 0) {
            System.out.println("-> CRÍTICO: " + frota.getVeiculosComManutencaoVencida() + " veículos com manutenção vencida circulando!");
        } else {
            System.out.println("-> Frota segura. Todos os " + frota.getQuantidadeVeiculos() + " veículos regularizados.");
        }
        System.out.println();
    }

    @Override
    public void visitar(Producao producao) {
        System.out.println("[INSPEÇÃO DE SEGURANÇA] - Produção");
        System.out.println("-> Nível de Risco Operacional: " + producao.getNivelRisco());
        if (producao.getNivelRisco().equalsIgnoreCase("Alto")) {
            System.out.println("-> OBRIGATÓRIO: Uso estrito de EPIs pesados nesta área.");
        }
        System.out.println();
    }
}
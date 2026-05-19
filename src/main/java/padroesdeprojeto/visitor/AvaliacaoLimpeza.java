/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package padroesdeprojeto.visitor;

/**
 *
 * @author gleisy
 */
// AvaliacaoLimpeza.java
public class AvaliacaoLimpeza implements VisitanteSetor {

    @Override
    public void visitar(Armazem armazem) {
        System.out.println("[AVALIAÇÃO DE LIMPEZA] - Armazém");
        System.out.println("-> Inspeção de poeira em pallets e corredores livres de entulho concluída.");
        System.out.println();
    }

    @Override
    public void visitar(Administrativo administrativo) {
        System.out.println("[AVALIAÇÃO DE LIMPEZA] - Administrativo");
        System.out.println("-> Coleta de lixo reciclável das salas e higienização de estações de trabalho ok.");
        System.out.println();
    }

    @Override
    public void visitar(Frota frota) {
        System.out.println("[AVALIAÇÃO DE LIMPEZA] - Frota");
        System.out.println("-> Lavagem externa e aspiração interna programada para os " + frota.getQuantidadeVeiculos() + " veículos.");
        System.out.println();
    }

    @Override
    public void visitar(Producao producao) {
        System.out.println("[AVALIAÇÃO DE LIMPEZA] - Produção");
        System.out.println("-> Resíduos gerados: " + producao.getResiduosGeradosKg() + "kg.");
        if (producao.getResiduosGeradosKg() > 500) {
            System.out.println("-> AVISO: Descarte de rejeitos industriais precisa ser esvaziado imediatamente.");
        } else {
            System.out.println("-> Volume de resíduos dentro da meta aceitável.");
        }
        System.out.println();
    }
}
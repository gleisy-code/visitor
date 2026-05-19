/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package padroesdeprojeto.visitor;

/**
 *
 * @author gleisy
 */
// Frota.java
public class Frota implements Setor {
    private int quantidadeVeiculos;
    private int veiculosComManutencaoVencida;

    public Frota(int quantidadeVeiculos, int veiculosComManutencaoVencida) {
        this.quantidadeVeiculos = quantidadeVeiculos;
        this.veiculosComManutencaoVencida = veiculosComManutencaoVencida;
    }

    // Getters
    public int getQuantidadeVeiculos() { return quantidadeVeiculos; }
    public int getVeiculosComManutencaoVencida() { return veiculosComManutencaoVencida; }

    @Override
    public void accept(VisitanteSetor visitante) {
        visitante.visitar(this);
    }
}

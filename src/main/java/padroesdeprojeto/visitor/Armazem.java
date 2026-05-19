/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package padroesdeprojeto.visitor;

/**
 *
 * @author gleisy
 */
// Armazem.java
public class Armazem implements Setor {
    private String responsavel;
    private int quantidadeEquipamentos;
    private boolean possuiProdutosInflamaveis;

    public Armazem(String responsavel, int quantidadeEquipamentos, boolean possuiProdutosInflamaveis) {
    this.responsavel = responsavel;
    this.quantidadeEquipamentos = quantidadeEquipamentos;
    this.possuiProdutosInflamaveis = possuiProdutosInflamaveis; // Corrigido aqui!
}

    // Getters
    public String getResponsavel() { return responsavel; }
    public int getQuantidadeEquipamentos() { return quantidadeEquipamentos; }
    public boolean isPossuiProdutosInflamaveis() { return possuiProdutosInflamaveis; }

    @Override
    public void accept(VisitanteSetor visitante) {
        visitante.visitar(this);
    }
}
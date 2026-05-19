/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package padroesdeprojeto.visitor;

/**
 *
 * @author gleisy
 */
// Administrativo.java
public class Administrativo implements Setor {
    private int quantidadeColaboradores;
    private int computadoresLigados;

    public Administrativo(int quantidadeColaboradores, int computadoresLigados) {
        this.quantidadeColaboradores = quantidadeColaboradores;
        this.computadoresLigados = computadoresLigados;
    }

    // Getters
    public int getQuantidadeColaboradores() { return quantidadeColaboradores; }
    public int getComputadoresLigados() { return computadoresLigados; }

    @Override
    public void accept(VisitanteSetor visitante) {
        visitante.visitar(this);
    }
}
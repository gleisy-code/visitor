/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package padroesdeprojeto.visitor;

/**
 *
 * @author gleisy
 */
// Producao.java
public class Producao implements Setor {
    private String nivelRisco; // Baixo, Médio, Alto
    private int residuosGeradosKg;

    public Producao(String nivelRisco, int residuosGeradosKg) {
        this.nivelRisco = nivelRisco;
        this.residuosGeradosKg = residuosGeradosKg;
    }

    // Getters
    public String getNivelRisco() { return nivelRisco; }
    public int getResiduosGeradosKg() { return residuosGeradosKg; }

    @Override
    public void accept(VisitanteSetor visitante) {
        visitante.visitar(this);
    }
}
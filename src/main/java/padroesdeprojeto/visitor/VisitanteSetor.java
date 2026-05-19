/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package padroesdeprojeto.visitor;

/**
 *
 * @author gleisy
 */
// VisitanteSetor.java
public interface VisitanteSetor {
    void visitar(Armazem armazem);
    void visitar(Administrativo administrativo);
    void visitar(Frota frota);
    void visitar(Producao producao);
}

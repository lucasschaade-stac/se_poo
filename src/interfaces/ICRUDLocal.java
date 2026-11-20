/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package interfaces;

import entidades.Local;
import java.util.List;

/**
 *
 * @author lucas_schaade
 */
public interface ICRUDLocal {
    Local inserir(Local ct);
    Local alterar(Local ct);
    void deletar(int id);
    Local consultar(int id);
    List<Local> consultar();
    
}

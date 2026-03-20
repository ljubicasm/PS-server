/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package repository;

import java.util.List;

/**
 *
 * @author SEma
 */
public interface Repository<T, K> {
    int dodaj(T param) throws Exception;

    int izmeni(T param) throws Exception;

    int obrisi(T param) throws Exception;

    List<T> vratiSve(T param) throws Exception;

    T vratiJednog(T param) throws Exception;
    
    List<T> vratiSvePoKriterijumu(T param,K kriterijum) throws Exception;
}

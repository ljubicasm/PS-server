/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacije.porudzbina;

import domen.Porudzbina;
import operacije.AbstractGenericOperation;

/**
 *
 * @author SEma
 */
public class KreirajPorudzbinu extends AbstractGenericOperation {
    int id;

    public int getId() {
        return id;
    }
    
    @Override
    protected void preduslovi(Object param) throws Exception {
        if (param == null || !(param instanceof Porudzbina)) {
            throw new Exception("Pogresni podaci porudzbine!");
        }
    }

    @Override
    protected void izvrsiOperaciju(Object param) throws Exception {
        id = repository.dodaj((Porudzbina)param);
    }

    
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacije.stavkaporudzbine;

import domen.StavkaPorudzbine;
import operacije.AbstractGenericOperation;

/**
 *
 * @author SEma
 */
public class DodajStavkuPorudzbine extends AbstractGenericOperation {

    @Override
    protected void preduslovi(Object param) throws Exception {
        if (param == null || !(param instanceof StavkaPorudzbine)) {
            throw new Exception("Nepravilni podaci stavke!");
        }
    }

    @Override
    protected void izvrsiOperaciju(Object param) throws Exception {
        repository.dodaj((StavkaPorudzbine) param);
    }
    
}

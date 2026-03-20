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
public class IzmeniPorudzbinu extends AbstractGenericOperation {
    int broj = -1;
    
    public int getBroj() {
        return broj;
    }
    
    @Override
    protected void preduslovi(Object param) throws Exception {
        if (param == null || !(param instanceof Porudzbina)) {
            throw new Exception("Invalid data!");
        }
    }

    @Override
    protected void izvrsiOperaciju(Object param) throws Exception {
        broj = repository.izmeni((Porudzbina)param);
    }

}

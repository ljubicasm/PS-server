/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacije.kupac;

import domen.Kupac;
import operacije.AbstractGenericOperation;

/**
 *
 * @author SEma
 */
public class IzmeniKupca extends AbstractGenericOperation {
    int broj = -1;
    
    public int getBroj() {
        return broj;
    }
    
    @Override
    protected void preduslovi(Object param) throws Exception {
        if (param == null || !(param instanceof Kupac)) {
            throw new Exception("Invalid data!");
        }
    }

    @Override
    protected void izvrsiOperaciju(Object param) throws Exception {
        broj = repository.izmeni((Kupac)param);
    }

}

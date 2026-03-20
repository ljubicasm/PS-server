/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacije.kupac;

import domen.GenericEntity;
import domen.Kupac;
import java.util.List;
import operacije.AbstractGenericOperation;

/**
 *
 * @author SEma
 */
public class VratiSveKupce extends AbstractGenericOperation{    
    private List<GenericEntity> kupci;

    public List<GenericEntity> getKupci() {
        return kupci;
    }

    @Override
    protected void preduslovi(Object param) throws Exception {
        
    }

    @Override
    protected void izvrsiOperaciju(Object param) throws Exception {
        kupci = repository.vratiSve((Kupac) param);
    }
    
}

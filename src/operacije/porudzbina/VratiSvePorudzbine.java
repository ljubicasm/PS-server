/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacije.porudzbina;

import domen.GenericEntity;
import domen.Porudzbina;
import java.util.List;
import operacije.AbstractGenericOperation;

/**
 *
 * @author SEma
 */
public class VratiSvePorudzbine extends AbstractGenericOperation {
    private List<GenericEntity> porudzbine;

    public List<GenericEntity> getPorudzbine() {
        return porudzbine;
    }

    @Override
    protected void preduslovi(Object param) throws Exception {
        
    }

    @Override
    protected void izvrsiOperaciju(Object param) throws Exception {
        porudzbine = repository.vratiSve((Porudzbina) param);
    }
    
}

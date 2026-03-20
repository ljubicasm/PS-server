/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacije.roba;

import domen.GenericEntity;
import domen.Roba;
import java.util.List;
import operacije.AbstractGenericOperation;

/**
 *
 * @author SEma
 */
public class VratiSvuRobu extends AbstractGenericOperation {
    private List<GenericEntity> roba;

    public List<GenericEntity> getRoba() {
        return roba;
    }

    @Override
    protected void preduslovi(Object param) throws Exception {
        
    }

    @Override
    protected void izvrsiOperaciju(Object param) throws Exception {
        roba = repository.vratiSve((Roba) param);

    }
    
}

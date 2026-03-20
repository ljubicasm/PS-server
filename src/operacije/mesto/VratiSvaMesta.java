/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacije.mesto;

import domen.GenericEntity;
import domen.Mesto;
import java.util.List;
import operacije.AbstractGenericOperation;

/**
 *
 * @author SEma
 */
public class VratiSvaMesta extends AbstractGenericOperation {
    private List<GenericEntity> mesta;

    public List<GenericEntity> getMesta() {
        return mesta;
    }

    @Override
    protected void preduslovi(Object param) throws Exception {
        
    }

    @Override
    protected void izvrsiOperaciju(Object param) throws Exception {
        mesta = repository.vratiSve((Mesto) param);
    }
    
}

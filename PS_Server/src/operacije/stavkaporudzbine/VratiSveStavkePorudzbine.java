/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacije.stavkaporudzbine;

import domen.GenericEntity;
import domen.StavkaPorudzbine;
import java.util.List;
import operacije.AbstractGenericOperation;

/**
 *
 * @author SEma
 */
public class VratiSveStavkePorudzbine extends AbstractGenericOperation {
    private List<GenericEntity> stavkePorudzbine;

    public List<GenericEntity> getStavkePorudzbine() {
        return stavkePorudzbine;
    }
    
    @Override
    protected void preduslovi(Object param) throws Exception {
        
    }

    @Override
    protected void izvrsiOperaciju(Object param) throws Exception {
        stavkePorudzbine = repository.vratiSve((StavkaPorudzbine) param);
    }
    
}

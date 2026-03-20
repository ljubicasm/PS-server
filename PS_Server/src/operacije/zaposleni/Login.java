/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacije.zaposleni;


import domen.Zaposleni;
import java.util.List;
import operacije.AbstractGenericOperation;

/**
 *
 * @author SEma
 */
public class Login extends AbstractGenericOperation{

    List<Zaposleni> zaposleni;
    
    @Override
    protected void preduslovi(Object param) throws Exception {
    }

    @Override
    protected void izvrsiOperaciju(Object param) throws Exception {
        zaposleni = repository.vratiSve(new Zaposleni());
    }

    public List<Zaposleni> getZaposleni() {
        return zaposleni;
    }
}

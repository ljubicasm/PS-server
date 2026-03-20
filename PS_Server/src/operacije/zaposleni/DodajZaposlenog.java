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
public class DodajZaposlenog extends AbstractGenericOperation {

    List<Zaposleni> zaposleni;

    @Override
    protected void preduslovi(Object param) throws Exception {
        zaposleni = repository.vratiSve(new Zaposleni());
        Zaposleni z = (Zaposleni) param;
        if (param == null || !(param instanceof Zaposleni)) {
            throw new Exception("Nevazeci korisnicki podaci!");
        }
        if (zaposleni.contains(z)) {
            throw new Exception("Zaposleni vec postoji!");
        }
    }

    @Override
    protected void izvrsiOperaciju(Object param) throws Exception {
        repository.dodaj((Zaposleni) param);
    }

}

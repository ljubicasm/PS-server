/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kontoler;

import domen.GenericEntity;
import domen.Kupac;
import domen.Mesto;
import domen.Porudzbina;
import domen.Roba;
import domen.StavkaPorudzbine;
import domen.Zaposleni;
import java.util.List;
import operacije.AbstractGenericOperation;
import operacije.kupac.IzmeniKupca;
import operacije.kupac.KreirajKupca;
import operacije.kupac.ObrisiKupca;
import operacije.kupac.VratiSveKupce;
import operacije.mesto.VratiSvaMesta;
import operacije.porudzbina.IzmeniPorudzbinu;
import operacije.porudzbina.KreirajPorudzbinu;
import operacije.porudzbina.ObrisiPorudzbinu;
import operacije.porudzbina.VratiSvePorudzbine;
import operacije.roba.IzmeniRobu;
import operacije.roba.VratiSvuRobu;
import operacije.stavkaporudzbine.DodajStavkuPorudzbine;
import operacije.stavkaporudzbine.ObrisiStavkuPorudzbine;
import operacije.stavkaporudzbine.VratiSveStavkePorudzbine;
import operacije.zaposleni.DodajZaposlenog;
import operacije.zaposleni.Login;
import repository.Repository;
import repository.db.impl.RepositoryDbGeneric;

/**
 *
 * @author SEma
 */
public class Kontroler {
    private final Repository repositoryDbGeneric;
    
    private static Kontroler instance;
    
    private Kontroler() {
        this.repositoryDbGeneric = new RepositoryDbGeneric();
    }
    
    public static Kontroler getInstance() {
        if (instance == null) {
            instance = new Kontroler();
        }
        return instance;
    }
    
    public void dodajZaposlenog(Zaposleni z) throws Exception {
        AbstractGenericOperation operacija = new DodajZaposlenog();
        operacija.izvrsi(z);
    }
    
    public Zaposleni login(String username, String password) throws Exception {
        AbstractGenericOperation operacija = new Login();
        operacija.izvrsi(new Zaposleni());
        List<Zaposleni> zaposleni = ((Login) operacija).getZaposleni();
        for (Zaposleni user : zaposleni) {
            if (user.getUsername().equals(username) && user.getPassword().equals(password)) {
                System.out.println("Zaposleni pronadjen!");
                return user;
            }
        }
        throw new Exception("Korisnik ne postoji!");
    }

    public List<GenericEntity> vratiSvaMesta() throws Exception {
        AbstractGenericOperation mesta  = new VratiSvaMesta();
        mesta.izvrsi(new Mesto());
        return ((VratiSvaMesta) mesta).getMesta();
    }

    public List<GenericEntity> vratiSvuRobu() throws Exception {
        AbstractGenericOperation roba  = new VratiSvuRobu();
        roba.izvrsi(new Roba());
        return ((VratiSvuRobu) roba).getRoba();
    }

    public List<GenericEntity> vratiSveKupce() throws Exception {
        AbstractGenericOperation kupci  = new VratiSveKupce();
        kupci.izvrsi(new Kupac());
        return ((VratiSveKupce) kupci).getKupci();
    }

    public List<GenericEntity> vratiSvePorudzbine() throws Exception {
        AbstractGenericOperation porudzbine  = new VratiSvePorudzbine();
        porudzbine.izvrsi(new Porudzbina());
        return ((VratiSvePorudzbine) porudzbine).getPorudzbine();
    }

    public List<GenericEntity> vratiSveStavkePorudzbine() throws Exception {
        AbstractGenericOperation stavkePorudzbine  = new VratiSveStavkePorudzbine();
        stavkePorudzbine.izvrsi(new StavkaPorudzbine());
        return ((VratiSveStavkePorudzbine) stavkePorudzbine).getStavkePorudzbine();
    }

    public Object izmeniKupca(Kupac kupacZaIzmenu) throws Exception {
        AbstractGenericOperation izmeniKupca = new IzmeniKupca();
        izmeniKupca.izvrsi(kupacZaIzmenu);
        return ((IzmeniKupca) izmeniKupca).getBroj();
    }

    public Object dodajKupca(Kupac noviKupac) throws Exception {
        AbstractGenericOperation sacuvajKupcaa = new KreirajKupca();
        sacuvajKupcaa.izvrsi(noviKupac);
        return "Uspešno dodat kupac.";
    }
    public Object obrisiKupca(Kupac kupacZaBrisanje) throws Exception {
        AbstractGenericOperation obrisiKupca = new ObrisiKupca();
        obrisiKupca.izvrsi(kupacZaBrisanje);
        return ((ObrisiKupca) obrisiKupca).getBroj(); 
    }

    public Object dodajPorudzbinu(Porudzbina novaPorudzbina) throws Exception {
        AbstractGenericOperation sacuvajPorudzbinu = new KreirajPorudzbinu();
        sacuvajPorudzbinu.izvrsi(novaPorudzbina);
        return ((KreirajPorudzbinu) sacuvajPorudzbinu).getId();
    }

    public Object izmeniPorudzbinu(Porudzbina porudzbinaZaIzmenu) throws Exception {
        AbstractGenericOperation izmeniPorudzbinu = new IzmeniPorudzbinu();
        izmeniPorudzbinu.izvrsi(porudzbinaZaIzmenu);
        return ((IzmeniPorudzbinu) izmeniPorudzbinu).getBroj();
    }
    
    public Object obrisiPorudzbinu(Porudzbina porudzbinaZaBrisanje) throws Exception {
        AbstractGenericOperation obrisiPorudzbinu = new ObrisiPorudzbinu();
        obrisiPorudzbinu.izvrsi(porudzbinaZaBrisanje);
        return ((ObrisiPorudzbinu) obrisiPorudzbinu).getBroj(); 
    }

    public Object dodajStavkuPorudzbine(StavkaPorudzbine novaStavkaPorudzbine) throws Exception {
        AbstractGenericOperation dodajStavku = new DodajStavkuPorudzbine();
        dodajStavku.izvrsi(novaStavkaPorudzbine);
        return "Uspešno dodata stavka porudzbine.";
    }

    public Object obrisiStavkuPorudzbine(StavkaPorudzbine stavkaZaBrisanje) throws Exception{
        AbstractGenericOperation obrisiStavku = new ObrisiStavkuPorudzbine();
        obrisiStavku.izvrsi(stavkaZaBrisanje);
        return ((ObrisiStavkuPorudzbine) obrisiStavku).getBroj();
    }

    public Object izmeniRobu(Roba robaZaIzmenu) throws Exception {
        AbstractGenericOperation izmeniRobu = new IzmeniRobu();
        izmeniRobu.izvrsi(robaZaIzmenu);
        return ((IzmeniRobu) izmeniRobu).getBroj();
    }

    
}

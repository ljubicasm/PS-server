/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package nit;

import kontoler.Kontroler;
import domen.GenericEntity;
import domen.Kupac;
import domen.Porudzbina;
import domen.Roba;
import domen.StavkaPorudzbine;
import domen.Zaposleni;
import java.io.IOException;
import java.net.Socket;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import komunikacija.Odgovor;
import komunikacija.Posiljalac;
import komunikacija.Primalac;
import komunikacija.Zahtev;
import server.Server;

/**
 *
 * @author SEma
 */
public class ObradaKlijentskihZahteva extends Thread {
    Socket socket;
    Posiljalac posiljalac;
    Primalac primalac;
    Server server;
    Zaposleni zaposleni;
    boolean signal = true;
    
    public ObradaKlijentskihZahteva(Server server, Socket socket) {
        this.socket = socket;
        this.server = server;
        posiljalac = new Posiljalac(socket);
        primalac = new Primalac(socket);
    }

    public Zaposleni getZaposleni() {
        return zaposleni;
    }    

    @Override
    public void run() {
        while (signal) {
            try {
                Zahtev zahtev = (Zahtev) primalac.primi();
                Odgovor odgovor = null;
                try {
                    switch (zahtev.getOperacija()) {
                        case LOGIN:
                            Zaposleni z = (Zaposleni) zahtev.getParametar();
                            zaposleni = Kontroler.getInstance().login(z.getUsername(), z.getPassword());
                            int broj = server.dodajNovogZaposlenog(zaposleni);
                            if(broj == 0){
                                odgovor = new Odgovor(zaposleni, null);
                                server.addZaposleni(this);
                            } else if(broj == -1){
                                odgovor = new Odgovor(null, new Exception("Korisnik je već prijavljen!"));
                            }
                            break;
                        case LOGOUT:
                            server.removeZaposleni(this);
                            odgovor = new Odgovor(true, null);
                            signal = false;
                            break;
                        case VRATI_SVA_MESTA:
                            List<GenericEntity> mesta = Kontroler.getInstance().vratiSvaMesta();
                            odgovor = new Odgovor(mesta, null);
                            break;
                        case IZMENI_ROBU:
                            Roba robaZaIzmenu = (Roba) zahtev.getParametar();
                            odgovor = new Odgovor(Kontroler.getInstance().izmeniRobu(robaZaIzmenu), null);
                            break;    
                        case VRATI_SVU_ROBU:
                            List<GenericEntity> roba = Kontroler.getInstance().vratiSvuRobu();
                            odgovor = new Odgovor(roba, null);
                            break;
                        case DODAJ_KUPCA:
                            Kupac noviKupac = (Kupac) zahtev.getParametar();
                            odgovor = new Odgovor(Kontroler.getInstance().dodajKupca(noviKupac), null);
                            break;    
                        case IZMENI_KUPCA:
                            Kupac kupacZaIzmenu = (Kupac) zahtev.getParametar();
                            odgovor = new Odgovor(Kontroler.getInstance().izmeniKupca(kupacZaIzmenu), null);
                            break;
                        case OBRISI_KUPCA:
                            Kupac kupacZaBrisanje = (Kupac) zahtev.getParametar();
                            odgovor = new Odgovor(Kontroler.getInstance().obrisiKupca(kupacZaBrisanje), null);
                            break;
                        case VRATI_SVE_KUPCE:
                            List<GenericEntity> kupci = Kontroler.getInstance().vratiSveKupce();
                            odgovor = new Odgovor(kupci, null);
                            break;
                        case DODAJ_PORUDZBINU:
                            Porudzbina novaPorudzbina = (Porudzbina) zahtev.getParametar();
                            odgovor = new Odgovor(Kontroler.getInstance().dodajPorudzbinu(novaPorudzbina), null);
                            break;    
                        case IZMENI_PORUDZBINU:
                            Porudzbina porudzbinaZaIzmenu = (Porudzbina) zahtev.getParametar();
                            odgovor = new Odgovor(Kontroler.getInstance().izmeniPorudzbinu(porudzbinaZaIzmenu), null);
                            break;
                        case OBRISI_PORUDZBINU:
                            Porudzbina porudzbinaZaBrisanje = (Porudzbina) zahtev.getParametar();
                            odgovor = new Odgovor(Kontroler.getInstance().obrisiPorudzbinu(porudzbinaZaBrisanje), null);
                            break;
                        case VRATI_SVE_PORUDZBINE:
                            List<GenericEntity> porudzbine = Kontroler.getInstance().vratiSvePorudzbine();
                            odgovor = new Odgovor(porudzbine, null);
                            break;
                        case DODAJ_STAVKU_PORUDZBINE:
                            StavkaPorudzbine novaStavkaPorudzbine = (StavkaPorudzbine) zahtev.getParametar();
                            odgovor = new Odgovor(Kontroler.getInstance().dodajStavkuPorudzbine(novaStavkaPorudzbine), null);
                            break;
                        case OBRISI_STAVKU_PORUDZBINE:
                            StavkaPorudzbine stavkaZaBrisanje = (StavkaPorudzbine) zahtev.getParametar();
                            odgovor = new Odgovor(Kontroler.getInstance().obrisiStavkuPorudzbine(stavkaZaBrisanje), null);
                            break;
                        case VRATI_SVE_STAVKE_PORUDZBINE:
                            List<GenericEntity> stavkePorudzbine = Kontroler.getInstance().vratiSveStavkePorudzbine();
                            odgovor = new Odgovor(stavkePorudzbine, null);
                            break;    
                    }
                
                } catch (Exception e) {
                    e.printStackTrace();
                    odgovor = new Odgovor(null, e);
                }
                posiljalac.posalji(odgovor);
            } catch (Exception ex) {
                Logger.getLogger(ObradaKlijentskihZahteva.class.getName()).log(Level.SEVERE, null, ex);
            }
        
        }
    
    }  
    
    public void prekini(){
        signal = false;
        try {
            socket.close();
        } catch (IOException ex) {
            Logger.getLogger(ObradaKlijentskihZahteva.class.getName()).log(Level.SEVERE, null, ex);
        }
        interrupt();
    }
}

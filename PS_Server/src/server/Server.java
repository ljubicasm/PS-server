/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package server;

import domen.Zaposleni;
import form.PortForma;
import form.ServerForma;
import form.ZaposleniTableModel;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;
import nit.ObradaKlijentskihZahteva;

/**
 *
 * @author SEma
 */
public class Server extends Thread{
    private ServerSocket serverSocket;
    private List<ObradaKlijentskihZahteva> klijenti = new ArrayList<>();
    private List<Zaposleni> sviZaposleni = new ArrayList<>();
    private ServerForma forma;
    private boolean signal = true;

    public Server(ServerForma form) {
        try {
            int port = getPort();
            this.serverSocket = new ServerSocket(port);
            this.forma = form;

            start();
        } catch (IOException ex) {
            Logger.getLogger(Server.class.getName()).log(Level.SEVERE, null, ex);
        }
    }  

    @Override
    public void run() {
        try {
            //int port = getPort();
            //serverSocket = new ServerSocket(port);
            while (signal) {
                System.out.println("Server je ukljucen!");
                Socket socket = serverSocket.accept();
                System.out.println("Klijent je povezan!");
                ObradaKlijentskihZahteva obradaKlijentskihZahteva = new ObradaKlijentskihZahteva(this, socket);
                klijenti.add(obradaKlijentskihZahteva);
                obradaKlijentskihZahteva.start();                   
            } 
        } catch (Exception ex) {
                    //Logger.getLogger(Server.class.getName()).log(Level.SEVERE, null, ex);
                }
                 
    }

    public ServerSocket getServerSocket() {
        return serverSocket;
    }

    public void setServerSocket(ServerSocket serverSocket) {
        this.serverSocket = serverSocket;
    }

    public List<ObradaKlijentskihZahteva> getKlijenti() {
        return klijenti;
    }

    public void setKlijenti(List<ObradaKlijentskihZahteva> klijenti) {
        this.klijenti = klijenti;
    }

    public List<Zaposleni> getSviZaposleni() {
        return sviZaposleni;
    }

    public void setSviZaposleni(List<Zaposleni> sviZaposleni) {
        this.sviZaposleni = sviZaposleni;
    }
    
    
    private int getPort() throws FileNotFoundException, IOException {
        Properties properties = new Properties();
        properties.load(new FileInputStream("D:\\Documents\\NetBeansProjects\\PS_Server\\config/dbconfig.properties"));
        return Integer.valueOf(properties.getProperty("port"));
    }
    
    
    public void zaustaviServer(){
        signal = false;
        try {
            /*for (ObradaKlijentskihZahteva k : klijenti) {
                k.prekini();
            }*/
            serverSocket.close();
            System.out.println("Server je iskljucen!");
        } catch (IOException ex) {
            ex.printStackTrace();
            Logger.getLogger(Server.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public int dodajNovogZaposlenog(Zaposleni zaposleni) {
        if (sviZaposleni.contains(zaposleni)) {
            return -1;
        }
        sviZaposleni.add(zaposleni);
        return 0;
    }

    public void addZaposleni(ObradaKlijentskihZahteva okz) {
        ((ZaposleniTableModel) forma.getTblZaposleni().getModel()).dodaj(okz.getZaposleni());
    }

    public void removeZaposleni(ObradaKlijentskihZahteva okz) {
        sviZaposleni.remove(okz);
        sviZaposleni.remove(okz.getZaposleni());
        ((ZaposleniTableModel) forma.getTblZaposleni().getModel()).obrisi(okz.getZaposleni());
    }
}

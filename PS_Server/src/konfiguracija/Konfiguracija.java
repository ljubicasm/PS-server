/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package konfiguracija;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author SEma
 */
public class Konfiguracija {
    private static Konfiguracija instance;
    private Properties konfigDB;

    public Konfiguracija() {
        try {
            konfigDB = new Properties();
            konfigDB.load(new FileInputStream("D:\\Documents\\NetBeansProjects\\PS_Server\\config/dbconfig.properties"));
        } catch (FileNotFoundException ex) {
            Logger.getLogger(Konfiguracija.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(Konfiguracija.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }

    public static Konfiguracija getInstance() {
        if(instance==null)
            instance = new Konfiguracija();
        return instance;
    }

    public String getProperty(String key){
        return konfigDB.getProperty(key, "n/a");
    }
    public void setProperty(String key, String value){
        konfigDB.setProperty(key, value);
    }   
    
    public void sacuvaj(){
        try {
            konfigDB.store(new FileOutputStream("D:\\Documents\\NetBeansProjects\\PS_Server\\config/dbconfig.properties"), null);
        } catch (FileNotFoundException ex) {
            Logger.getLogger(Konfiguracija.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(Konfiguracija.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    
    
    
    
}

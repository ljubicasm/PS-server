/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacije;

import repository.db.DbRepository;
import repository.db.impl.RepositoryDbGeneric;

/**
 *
 * @author SEma
 */
public abstract class AbstractGenericOperation {
    protected final DbRepository repository;

    public AbstractGenericOperation() {
        this.repository = new RepositoryDbGeneric();
    }

    public final void izvrsi(Object param) throws Exception {
        try {
            preduslovi(param);
            pokreniTransakciju();
            izvrsiOperaciju(param);
            commit();
        } catch (Exception ex) {
            ex.printStackTrace();
            rollback();
            throw ex;
        } finally {
            disconnect();
        }
    }

    // Operation-specific method
    protected abstract void preduslovi(Object param) throws Exception;

    // Operation-specific method
    protected abstract void izvrsiOperaciju(Object param) throws Exception;

    private void pokreniTransakciju() throws Exception {
        ((DbRepository) repository).connect();
    }

    private void commit() throws Exception {
        ((DbRepository) repository).commit();
    }

    private void rollback() throws Exception {
        ((DbRepository) repository).rollback();
    }

    private void disconnect() throws Exception {
        ((DbRepository) repository).disconnect();
    }
}

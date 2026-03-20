/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repository.db;

import repository.Repository;

/**
 *
 * @author SEma
 */
public interface DbRepository <T, K> extends Repository<T, K> {
    
    default void connect() throws Exception {
        DbConnection.getInstance().getConnection();
    }
    
    default void disconnect() throws Exception {
        DbConnection.getInstance().getConnection().close();
    }
    
    default void commit() throws Exception {
        DbConnection.getInstance().getConnection().commit();
    }
    
    default void rollback() throws Exception {
        DbConnection.getInstance().getConnection().rollback();
    }
}

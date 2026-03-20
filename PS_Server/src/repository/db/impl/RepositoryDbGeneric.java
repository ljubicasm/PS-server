/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repository.db.impl;

import domen.GenericEntity;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import repository.db.DbConnection;
import repository.db.DbRepository;
import javafx.util.Pair;

/**
 *
 * @author SEma
 */
public class RepositoryDbGeneric implements DbRepository<GenericEntity, Object>{

    @Override
    public int dodaj(GenericEntity param) throws Exception {
        try {
            Connection connection = DbConnection.getInstance().getConnection();
            Statement statement = connection.createStatement();
            StringBuilder sb = new StringBuilder();
            
            sb.append("INSERT INTO ")
                    .append(param.getTableName())
                    .append("(")
                    .append(param.getInsertColumns())
                    .append(")")
                    .append(" VALUES (")
                    .append(param.getInsertValues())
                    .append(")");
            String sql = sb.toString();
            System.out.println(sql);
            statement.executeUpdate(sql, Statement.RETURN_GENERATED_KEYS);
            ResultSet rsKeys = statement.getGeneratedKeys();
            int id = -1;
            if (rsKeys.next()) {
                id = rsKeys.getInt(1);
                param.setId(id);
            }
            rsKeys.close();
            statement.close();
            return id;
        } catch (SQLException ex) {
            throw ex;
        }
    }

    @Override
    public int izmeni(GenericEntity param) throws Exception {
        try {

            Connection connection = DbConnection.getInstance().getConnection();
            Statement statement = connection.createStatement();
            StringBuilder sb = new StringBuilder();
            
            sb.append("UPDATE ")
                    .append(param.getTableName())
                    .append(" SET ")
                    .append(param.getUpdateValues())
                    .append(" WHERE ")
                    .append(param.getID());
            String sql = sb.toString();
            System.out.println(sql);
            int number = statement.executeUpdate(sql);

            statement.close();
            return number;
        } catch (Exception ex) {
            ex.printStackTrace();
            throw new Exception("Update objekta DB greska: \n" + ex.getMessage());
        }
    }

    @Override
    public int obrisi(GenericEntity param) throws Exception {
        try {

            Connection connection = DbConnection.getInstance().getConnection();
            Statement statement = connection.createStatement();
            StringBuilder sb = new StringBuilder();
            
            sb.append("DELETE FROM ")
                    .append(param.getTableName())
                    .append(" WHERE ")
                    .append(param.getID());
            String sql = sb.toString();
            System.out.println(sql);
            int number = statement.executeUpdate(sql);

            statement.close();
            return number;
        } catch (Exception ex) {
            ex.printStackTrace();
            throw new Exception("Brisanje objekta DB greska: \n" + ex.getMessage());
        }
    }

    @Override
    public List<GenericEntity> vratiSve(GenericEntity param) throws Exception {
        List<GenericEntity> generics = new ArrayList<>();
        Connection connection = DbConnection.getInstance().getConnection();
        Statement statement = connection.createStatement();

        StringBuilder sb = new StringBuilder();
        sb.append("SELECT * FROM ")
                .append(param.getTableName())
                .append(param.getJoinText());
        String sql = sb.toString();
        System.out.println(sql);
        ResultSet rs = statement.executeQuery(sql); 
        
        int i = 0;
        while (rs.next()) {
            System.out.println("int i:" + ++i);
            generics.add(param.getEntity(rs));
        }
        System.out.println("repository.db.impl.DbRepositoryGeneric.getAll() list:" + generics);
        rs.close();
        statement.close();
        return generics;
    }

    @Override
    public GenericEntity vratiJednog(GenericEntity param) throws Exception {
        GenericEntity genericEntity = null;

        Connection connection = DbConnection.getInstance().getConnection();
        Statement statement = connection.createStatement();
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT * FROM ")
                .append(param.getTableName())
                .append(param.getJoinText())
                .append(" WHERE ")
                .append(param.getID());
        String sql = sb.toString();
        System.out.println(sql);
        ResultSet rs = statement.executeQuery(sql);
        while (rs.next()) {
            genericEntity = param.getEntity(rs);
        }
        statement.close();

        return genericEntity;
    }

    @Override
    public List<GenericEntity> vratiSvePoKriterijumu(GenericEntity param, Object kriterijum) throws Exception {
        List<GenericEntity> generics = new ArrayList<>();
        Pair<String, String> p = kriterijum instanceof Pair ? (Pair) kriterijum: new Pair<String,String>("id","-1");
        Connection connection = DbConnection.getInstance().getConnection();
        Statement statement = connection.createStatement();

        StringBuilder sb = new StringBuilder();
        sb.append("SELECT * FROM ")
                .append(param.getTableName())
                .append(param.getJoinText())
                .append(" WHERE ")
                .append(p.getKey())
                .append("=")
                .append(p.getValue());
        String sql = sb.toString();
        System.out.println("repository.db.impl.DbRepositoryGeneric.vratiSvePoKriterijumu(), sql je:" + sql);
        ResultSet rs = statement.executeQuery(sql);
        int i = 0;
        while (rs.next()) {
            System.out.println("int i:" + ++i);
            generics.add(param.getEntity(rs));
        }
        System.out.println("repository.db.impl.DbRepositoryGeneric.vratiSvePoKriterijumu(), lista je:" + generics);
        statement.close();
        return generics;
    }
    
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.uv.tcswpractica03;

import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.hibernate.Session;
import org.hibernate.Transaction;

/**
 *
 * @author shtven
 */
public class DAOEmpleados implements IDAOGeneral<Empleados, Long> {

    @Override
    public boolean guardar(Empleados pojo) {
        Session session = HibernateUtils.getSession();
        Transaction t = session.beginTransaction();

        session.save(pojo);
        t.commit();
        session.close();
        return true;
    }

    @Override
    public Empleados eliminar(Long id) {
        Session session = HibernateUtils.getSession();
        Transaction t = session.beginTransaction();
        Empleados emp = session.get(Empleados.class, id);
        
        if(emp != null){
            session.delete(emp);
            t.commit();
            session.close();
            return emp;
            
        }else{
            session.close();
            return null;
        }
    }

    @Override
    public Empleados modificar(Empleados pojo, Long id) {
        Session session = HibernateUtils.getSession();
        Transaction t = session.beginTransaction();
        Empleados emp = session.get(Empleados.class, id);
        if(emp != null){
            emp.setNombre(pojo.getNombre());
            emp.setDireccion(pojo.getDireccion());
            emp.setTelefono(pojo.getTelefono());
            session.update(emp);
            t.commit();
            session.close();
            return emp;
            
        }else{
            session.close();
            return null;
        }
    }

    @Override
    public Empleados findById(Long id) {
        Session session = HibernateUtils.getSession();
        Empleados emp = session.get(Empleados.class, id);
        if(emp != null){
            session.close();
            return emp;
            
        }else{
            session.close();
            return null;
        }
    }

    @Override
    public List<Empleados> findAll() {
        Session session = HibernateUtils.getSession();
        List<Empleados> emps = null;
        emps = session.createQuery("FROM Empleados", Empleados.class).list();
            session.close();
        
        
        return emps;
    }

}

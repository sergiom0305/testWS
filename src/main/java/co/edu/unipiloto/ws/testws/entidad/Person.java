/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.edu.unipiloto.ws.testws.entidad;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

/**
 *
 * @author User
 */

@XmlRootElement(name = "persona")
@XmlType(propOrder = {"id","fullName","age"})
public class Person {
    
    private int id;
    private String fullName;
    private int age;
    private double salario;

    private static final double SALARIO_MINIMO = 1300000;
    
    public Person() {
    }

    private void calcularSalario() {
        this.salario = (edad * SALARIO_MINIMO) / 3;
    }
    
    @XmlElement
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    @XmlElement
    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    @XmlElement
    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
    
     public double getSalario() {
        return salario;
    }
    
}

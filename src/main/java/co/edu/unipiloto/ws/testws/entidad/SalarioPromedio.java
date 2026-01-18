/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.edu.unipiloto.ws.testws.entidad;

/**
 *
 * @author User
 */
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class SalarioPromedio {

    private double promedio;

    public SalarioPromedio() {
    }

    public SalarioPromedio(double promedio) {
        this.promedio = promedio;
    }

    public double getPromedio() {
        return promedio;
    }

    public void setPromedio(double promedio) {
        this.promedio = promedio;
    }
}


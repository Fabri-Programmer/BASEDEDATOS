/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pruebabasededatos;

import java.sql.ResultSet;
import java.sql.Statement;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author UPN
 */
public class CAlumnos {
    
    public void mostrarAlumnos(JTable paramTablaAlumnos ){
        Cconexion  objetoconexion = new Cconexion();
        
        DefaultTableModel modelo = new DefaultTableModel();
        
        String sql = "";
        
        
        
        modelo.addColumn("Codigo");
        modelo.addColumn("Dni");
        modelo.addColumn("Nombres");
        modelo.addColumn("Apellidos");
        modelo.addColumn("Edad");
        
        paramTablaAlumnos.setModel(modelo);
        
        sql="select * from Alumnos;";
        
        String [] datos  = new  String[5];
        
        Statement st;
        
        try
        {
            st= objetoconexion.EstablecerConexion().createStatement();
            
            ResultSet rs = st.executeQuery(sql);     
            
            while(rs.next())
            {
                datos[0] = rs.getString(1);
                datos[1] = rs.getString(2);
                datos[2] = rs.getString(3);
                datos[3] = rs.getString(4);
                datos[4] = rs.getString(5);
                
                modelo.addRow(datos);
            }
            
            paramTablaAlumnos.setModel(modelo);
            
            
            
        }catch(Exception e)
        {
            JOptionPane.showMessageDialog(null,"No se mostraron correctamente los registros, error"+e.toString());
        }
        
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pruebabasededatos;

import java.sql.Connection;
import java.sql.DriverManager;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.JTextField;

/**
 *
 * @author UPN
 */
public class Cconexion {
    
    Connection conectar = null;
    
    String usuario = "root2";
    String contraseña = "root2";
    String bd = "alumnosDB";
    String ip = "localhost";   
    String puerto = "1433";
    
    public Connection EstablecerConexion()
    {
        try{
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            String cadena = "jdbc:sqlserver://"+ip+":"+puerto+";"+"databaseName"+bd+";"+"encrypt=true;trustServerCertificate=true";
                   
            conectar = DriverManager.getConnection(cadena,usuario,contraseña);
            JOptionPane.showMessageDialog(null,"Se conecta correctamente a la base de datos");
            
        }catch(Exception e){
            JOptionPane.showMessageDialog(null,"No se agrego correctamente");
        }
        return conectar;
    }
    
    public void SeleccionarAlumnos
        (JTable paramTablaAlumnos, JTextField paramDNI, JTextField paramNombres ,JTextField paramCodigo,JTextField paramApellidos,JTextField paramEdad)
    {
        
        try{
            int fila = paramTablaAlumnos.getSelectedRow();
            
            if (fila>=0)
            {
                paramCodigo.setText(paramTablaAlumnos.getValueAt(fila,0).toString());
                paramDNI.setText(paramTablaAlumnos.getValueAt(fila,1).toString());
                paramNombres.setText(paramTablaAlumnos.getValueAt(fila,2).toString());
                paramApellidos.setText(paramTablaAlumnos.getValueAt(fila,3).toString());
                paramEdad.setText(paramTablaAlumnos.getValueAt(fila,4).toString());
            }
            else
            {
              JOptionPane.showMessageDialog(null,"No se selecciono los registros, error1: ");  
            }
            
            
        }catch(Exception e){
           JOptionPane.showMessageDialog(null,"No se selecciono los registros, error1: "e.toString());
        }
        
        
        
    }


{

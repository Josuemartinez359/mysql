/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author Estudiantes
 */
public class usuarios {
     
        private final conector con;
        
        public usuarios(){
            con = new conector();
        }
        
        public void insertarUsuarios(String nombre, String apellido, String email,String telefono, String nickname, String clave){
            String sql = "INSERT INTO usuarios(nombre, apellido, email, telefono, nickname, clave) VALUES (?,?,?,?,?,?)";
            
            try(PreparedStatement ps = con.prepararStatement(sql)){
                ps.setString(1, nombre);
                ps.setString(2, apellido);
                ps.setString(3, email);
                ps.setString(4, telefono);
                ps.setString(5, nickname);
                ps.setString(6, clave);
                
                System.out.println("usuario registrado");
            }catch(SQLException e){
                System.out.println("error" + e.getMessage());
            }finally{
                con.desconectar();
            }
        }
}      
        
    
   

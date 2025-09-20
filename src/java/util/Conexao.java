/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author PTOLEDO
 */
public class Conexao {
    public static Connection getConexao() throws ClassNotFoundException, SQLException {
    String Driver = "com.mysql.cj.jdbc.Driver"; 
    String URL = "jdbc:mysql://localhost:3306/mad_skive";
    String user = "root";
    String password = "$Sql2795";
    Class.forName(Driver);
    Connection con = DriverManager.getConnection(URL,user,password);
    return con;
    }
}

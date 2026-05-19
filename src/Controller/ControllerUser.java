/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

/**
 *
 * @author Indera
 */

import Model.Connector;
import java.sql.*;

public class ControllerUser {
    public String login(String username, String password) throws SQLException {
        PreparedStatement ps = Connector.getConnection()
            .prepareStatement("SELECT username FROM users WHERE username=? AND password=?");
        ps.setString(1, username);
        ps.setString(2, password);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) return rs.getString("username");
        return null;
    }
}

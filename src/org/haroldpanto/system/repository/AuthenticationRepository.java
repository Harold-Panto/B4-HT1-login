package org.haroldpanto.system.repository;

import com.mysql.cj.jdbc.CallableStatement;
import org.haroldpanto.system.config.ConexionDB;
import org.haroldpanto.system.model.User;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AuthenticationRepository implements AuthenticationInterface {

    private ConexionDB conexionDB = ConexionDB.getInstanciaConexionDB();

    @Override
    public User login(String email, String password) {
        User user = null;
        try {
            CallableStatement callSP = (CallableStatement) conexionDB.getConnection().prepareCall("{call sp_login_user(?,?)}");
            callSP.setString(1, email);
            callSP.setString(2, password);
            ResultSet resultSet = callSP.executeQuery();
            if (resultSet.next()) {
                user = new User(
                    resultSet.getString("id_user"),
                    resultSet.getString("email"),
                    resultSet.getString("name"),
                    resultSet.getString("lastname"),
                    resultSet.getString("password"),
                    resultSet.getString("user")
                );
            }
            callSP.close();
        } catch (SQLException exception) {
            System.out.println("Error al validar login");
        }
        return user;
    }
}
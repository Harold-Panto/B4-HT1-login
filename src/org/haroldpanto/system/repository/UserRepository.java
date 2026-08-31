package org.haroldpanto.system.repository;

import com.mysql.cj.jdbc.CallableStatement;
import org.haroldpanto.system.config.ConexionDB;
import org.haroldpanto.system.model.User;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserRepository implements UserIterface {

    private CallableStatement callSP;

    private ConexionDB conexionDB = ConexionDB.getInstanciaConexionDB();

    @Override
    public void create(User user) {

        try {

            callSP = (CallableStatement) conexionDB.getConnection().prepareCall("{call sp_create_users(?,?,?,?,?)}");

            callSP.setString(1, user.getName());
            callSP.setString(2, user.getLastName());
            callSP.setString(3, user.getEmail());
            callSP.setString(4, user.getUser());
            callSP.setString(5, user.getPassword());
            callSP.execute();
            callSP.close(); // Libera los recursos 

        } catch (SQLException exception) {
            System.out.println("Error al crear usuarios");
        }
    }

    @Override
    public User findByEmail(String email) {
        User user = null;
        try {
            callSP = (CallableStatement) conexionDB.getConnection().prepareCall("{call sp_get_user_by_email(?)}");
            callSP.setString(1, email);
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
            System.out.println("Error al buscar usuario por email");
        }
        return user;
    }
}

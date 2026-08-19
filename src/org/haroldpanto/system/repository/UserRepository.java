
package org.haroldpanto.system.repository;

import com.mysql.cj.jdbc.CallableStatement;
import org.haroldpanto.system.config.ConexionDB;
import org.haroldpanto.system.model.User;

public class UserRepository  implements UserIterface{


    private CallableStatement callSP;

    private ConexionDB conexionDB = ConexionDB.getInstanciaConectionDB;
    
    @Override
    public void create(User user){

        try {

            callSP = (CallableStatement) conexionDB.getConnection().prepareCall("{call sp_create_users(?,?,?,?,?)}");

            callSP.setString(1, user.getName());

            callSP.setString(2, user.getLastName());

            callSP.setString(3, user.getEmail());

            callSP.setString(4, user.getUser());

            callSP.setString(5, user.getPassword());

            callSP.execute();

            callSP.close(); // Libera los recursos 

        } catch (Exception e) {

        }

    }

}

     


package com.vehicle.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.vehicle.model.User;
import com.vehicle.util.DBConnection;

public class UserDAO {

    public boolean register(User user) {

        boolean result = false;

        try {

            Connection con =
            DBConnection.getConnection();

            String sql =
            "insert into users(name,email,password,phone) values(?,?,?,?)";

            PreparedStatement ps =
            con.prepareStatement(sql);

            ps.setString(1,user.getName());
            ps.setString(2,user.getEmail());
            ps.setString(3,user.getPassword());
            ps.setString(4,user.getPhone());

            result = ps.executeUpdate() > 0;

        } catch(Exception e) {
            e.printStackTrace();
        }

        return result;
    }
}

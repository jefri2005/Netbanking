package com.project.Netbanking.repository;
import java.sql.Connection;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import javax.sql.DataSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.project.Netbanking.entity.User;
import java.util.List;

@Repository
public class UserRepository {
    @Autowired
    private DataSource dataSource;
        public User login(String username, String password) {       	
            String sql = "SELECT * FROM user WHERE username=? AND password=?";
            try (Connection con = dataSource.getConnection();
       	         PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, username);
                ps.setString(2, password);                
                ResultSet rs = ps.executeQuery();
                    if (rs.next()) {
                        User user = new User();
                        user.setCustomerid(rs.getInt("customer_id"));
                        user.setFullname(rs.getString("full_name"));
                        user.setEmail(rs.getString("email"));
                        user.setPhonenumber(rs.getString("phone_number"));
                        user.setUsername(rs.getString("username"));
                        user.setPassword(rs.getString("password"));
                        user.setAddress(rs.getString("address"));
                    return user;
                }
            }catch(Exception e){
                e.printStackTrace();
            }
            return null;
        }
        public boolean register(User user) {
        	

            String sql = "INSERT INTO user(full_name, email, phone_number, username, password, address) VALUES(?,?,?,?,?,?)";

            try (Connection con = dataSource.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, user.getFullname());
                ps.setString(2, user.getEmail());
                ps.setString(3, user.getPhonenumber());
                ps.setString(4, user.getUsername());
                ps.setString(5, user.getPassword());
                ps.setString(6, user.getAddress());

                int rows = ps.executeUpdate();
                return rows > 0;

            } catch (Exception e) {
                e.printStackTrace();
            }

            return false;
        }

        public List<User> getAllCustomers() {
            List<User> users = new ArrayList<>();
            String sql = "SELECT * FROM user";
            try (Connection con = dataSource.getConnection();
       	         PreparedStatement ps = con.prepareStatement(sql)) {
                ResultSet rs = ps.executeQuery();
                while (rs.next()) {
                    User user = new User();
                    user.setCustomerid(rs.getInt("customer_id"));
                    user.setFullname(rs.getString("full_name"));
                    user.setEmail(rs.getString("email"));
                    user.setPhonenumber(rs.getString("phone_number"));
                    user.setAddress(rs.getString("address"));
                    user.setUsername(rs.getString("username"));
                    user.setPassword( rs.getString("password"));
                    users.add(user);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return users;
        }        
    }




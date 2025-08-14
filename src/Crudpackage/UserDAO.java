package Crudpackage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import CrudPackage.ArrayList;
import CrudPackage.DBUtil;
import CrudPackage.User;

public class UserDAO {

	
	  // Add new user
		 public void addUser(User user) {
			 
			 String sql = "INSERT INTO users (name, email, age) VALUES (?, ?, ?)";
			 
			 try(Connection conn = DBUtil.getConnection();
					 PreparedStatement ps = conn.prepareStatement(sql))
					 {
						ps.setString(1, user.getName());
						ps.setString(2, user.getEmail());
						ps.setInt(3, user.getAge());
						ps.executeUpdate();
						System.out.println("User added successfully. ");
					 }catch (Exception e) {
						e.printStackTrace();
					}
		 }
		 
		    // View all users
		    public List<User> getAllUsers() {
		        List<User> users = new java.util.ArrayList();
		        String sql = "SELECT * FROM users";
		        try (Connection conn = DBUtil.getConnection();
		             PreparedStatement ps = conn.prepareStatement(sql);
		             ResultSet rs = ps.executeQuery()) {
		            while (rs.next()) {
		                users.add(new User(
		                    rs.getInt("id"),
		                    rs.getString("name"),
		                    rs.getString("email"),
		                    rs.getInt("age")
		                ));
		            }
		        } catch (Exception e) {
					e.printStackTrace();
				}
		        return users;
		    }
		    
		    
		    // Update user
		    public void updateUser(User user) {
		        String sql = "UPDATE users SET name=?, email=?, age=? WHERE id=?";
		        try (Connection conn = DBUtil.getConnection();
		             PreparedStatement ps = conn.prepareStatement(sql)) {
		            ps.setString(1, user.getName());
		            ps.setString(2, user.getEmail());
		            ps.setInt(3, user.getAge());
		            ps.setInt(4, user.getId());
		            ps.executeUpdate();
		            System.out.println("User updated successfully.");
		        } catch (SQLException e) {
		            e.printStackTrace();
		        }
		    }
		    
		    
		    // Delete user
		    public void deleteUser(int id) {
		        String sql = "DELETE FROM users WHERE id=?";
		        try (Connection conn = DBUtil.getConnection();
		             PreparedStatement ps = conn.prepareStatement(sql)) {
		            ps.setInt(1, id);
		            ps.executeUpdate();
		            System.out.println("User deleted successfully.");
		        } catch (SQLException e) {
		            e.printStackTrace();
		        }
		    }


}

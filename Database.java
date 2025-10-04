package application;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Database {
	    String DatabaseName="addappointmentform";
	    String DatabaseUser="root";
	    String DatabasePassword="";
	    String url = "jdbc:mysql://localhost/"+DatabaseName;
	    String create_new_appointment = "INSERT INTO appointment (fullName,age,doctor,email,phoneNumber,isOnline,address,isRobot) VALUES (?,?,?,?,?,?,?,?)";
	    String create_new_emergency_case = "INSERT INTO emergency (FullName,department,phoneNumber,emergencyDate) VALUES (?,?,?,?)";
	    String create_new_vaccination_form = "INSERT INTO vaccination (fullName,age,sex,email,confirmEmail,phoneNumber,vaccinationDate,dose,suffers,medicine,comment) VALUES (?,?,?,?,?,?,?,?,?,?,?)";
	    String create_new_contact_form = "INSERT INTO contact (To,Priority,subject,message) VALUES (?,?,?,?)";
	public void addAppointment(String full_name,String age,String doctor_name,String email,String phonenumber,boolean online,String address,boolean isrobot)  {
		System.out.println("inside addappointment");
		 int phonenumber1 = Integer.parseInt(phonenumber);
		 int age2 = Integer.parseInt(age);
	     try (Connection connection = DriverManager
	                .getConnection(url, DatabaseUser, DatabasePassword);

	 
	                // Step 2:Create a statement using connection object
	                PreparedStatement preparedStatement = connection.prepareStatement(create_new_appointment)) {
	                preparedStatement.setString(1, full_name);
	                preparedStatement.setInt(2, age2);
	                preparedStatement.setString(3, doctor_name);
	                preparedStatement.setString(4, email);
	                preparedStatement.setInt(5, phonenumber1);
	                preparedStatement.setBoolean(6, online);
	                preparedStatement.setString(7, address);
	                preparedStatement.setBoolean(8, isrobot);


	 

	                System.out.println(preparedStatement);
	        
	                // Step 3: Execute the query or update query
	                preparedStatement.executeUpdate();
	            } catch (SQLException e) {
	                // print SQL exception information
	            	e.printStackTrace();
	            }
	        }
	public void addEmergency(String full_name,String department_name,String phonenumber,String date)  {
		System.out.println("inside addEmergency");
		 int phonenumber1 = Integer.parseInt(phonenumber);
	     try (Connection connection = DriverManager
	                .getConnection(url, DatabaseUser, DatabasePassword);

	 
	                // Step 2:Create a statement using connection object
	                PreparedStatement preparedStatement = connection.prepareStatement(create_new_emergency_case)) {
	                preparedStatement.setString(1, full_name);
	                preparedStatement.setString(2, department_name);
	                preparedStatement.setInt(3, phonenumber1);
	                preparedStatement.setString(4, date);
	                System.out.println(preparedStatement);
	        
	                // Step 3: Execute the query or update query
	                preparedStatement.executeUpdate();
	            } catch (SQLException e) {
	                // print SQL exception information
	            	e.printStackTrace();
	            }
	        }
	
	public void addVaccinationAppointment(String full_name,String age,String sex,String email,String confirmEmail,String phoneNumber,String vaccinationDate,String dose, boolean suffer, boolean medicine, String comment)  {
		
		System.out.println("inside addVaccination");
		 int phonenumber1 = Integer.parseInt(phoneNumber);
		 int dose2 = Integer.parseInt(dose);
		 int age2 = Integer.parseInt(age);
	     try (Connection connection = DriverManager
	                .getConnection(url, DatabaseUser, DatabasePassword);

	 
	                // Step 2:Create a statement using connection object
	                PreparedStatement preparedStatement = connection.prepareStatement(create_new_vaccination_form)) {
	                preparedStatement.setString(1, full_name);
	                preparedStatement.setInt(2, age2);
	                preparedStatement.setString(3, sex);
	                preparedStatement.setString(4, email);
	                preparedStatement.setString(5, confirmEmail);
	                preparedStatement.setInt(6, phonenumber1);
	                preparedStatement.setString(7, vaccinationDate);
	                preparedStatement.setInt(8, dose2);
	                preparedStatement.setBoolean(9, suffer);
	                preparedStatement.setBoolean(10, medicine);
	                preparedStatement.setString(9, comment);
	 

	                System.out.println(preparedStatement);
	        
	                // Step 3: Execute the query or update query
	                preparedStatement.executeUpdate();
	            } catch (SQLException e) {
	                // print SQL exception information
	            	e.printStackTrace();
	            }
	        }

	
public void sendContact(String To,String Priority,String subject,String Content)  {
		
		System.out.println("inside sendConact");
	     try (Connection connection = DriverManager
	                .getConnection(url, DatabaseUser, DatabasePassword);

	 
	                // Step 2:Create a statement using connection object
	                PreparedStatement preparedStatement = connection.prepareStatement(create_new_contact_form)) {
	                preparedStatement.setString(1, To);
	                preparedStatement.setString(2, Priority);
	                preparedStatement.setString(3, subject);
	                preparedStatement.setString(4, Content);
	               
	 

	                System.out.println(preparedStatement);
	        
	                // Step 3: Execute the query or update query
	                preparedStatement.executeUpdate();
	            } catch (SQLException e) {
	                // print SQL exception information
	            	e.printStackTrace();
	            }
	        }

	
	
}

	
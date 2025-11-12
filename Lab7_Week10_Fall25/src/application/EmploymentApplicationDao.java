package application;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class EmploymentApplicationDao {

    public boolean applicationExists(String email) throws SQLException {
        Connection connection = null;
        PreparedStatement statement = null;
        List<EmploymentApplication> applications = new ArrayList<>();
        try {
            connection = Database.getDBConnection();
            connection.setAutoCommit(false);
            String query = "SELECT id, full_name, current_address, contact_number, highest_education, email_address, gender, date_available, desired_position, desired_salary, work_authorized, has_relatives, relatives_details, signature FROM employment_applications WHERE email_address = ?";
            statement = connection.prepareStatement(query);
            int counter = 1;
            statement.setString(counter++, email);
            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                EmploymentApplication application = new EmploymentApplication();
                application.setId(resultSet.getInt(1));
                application.setFullName(resultSet.getString(2));
                application.setCurrentAddress(resultSet.getString(3));
                application.setContactNumber(resultSet.getString(4));
                application.setHighestEducation(resultSet.getString(5));
                application.setEmailAddress(resultSet.getString(6));
                application.setGender(resultSet.getString(7));
                application.setDateAvailable(resultSet.getDate(8).toLocalDate());
                application.setDesiredPosition(resultSet.getString(9));
                application.setDesiredSalary(resultSet.getDouble(10));
                application.setWorkAuthorized(resultSet.getBoolean(11));
                application.setHasRelatives(resultSet.getBoolean(12));
                application.setRelativesDetails(resultSet.getString(13));
                application.setSignature(resultSet.getString(14));
                applications.add(application);
            }
            return applications.isEmpty() ? false : true;
        } catch (SQLException exception) {
            //logger.log(Level.SEVERE, exception.getMessage());
            throw exception;
        } finally {
            if (null != statement) {
                statement.close();
            }
            if (null != connection) {
                connection.close();
            }
        }
    }

    public int saveApplication(EmploymentApplication application) throws SQLException {
        Connection connection = null;
        PreparedStatement statement = null;
        ResultSet resultSet = null;
        try {
            connection = Database.getDBConnection();
            connection.setAutoCommit(false);
            String query = "INSERT INTO employment_applications(full_name, current_address, contact_number, highest_education, email_address, gender, date_available, desired_position, desired_salary, work_authorized, has_relatives, relatives_details, signature) VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
            statement = connection.prepareStatement(query, Statement.RETURN_GENERATED_KEYS);
            int counter = 1;
            statement.setString(counter++, application.getFullName());
            statement.setString(counter++, application.getCurrentAddress());
            statement.setString(counter++, application.getContactNumber());
            statement.setString(counter++, application.getHighestEducation());
            statement.setString(counter++, application.getEmailAddress());
            statement.setString(counter++, application.getGender());
            statement.setDate(counter++, java.sql.Date.valueOf(application.getDateAvailable()));
            statement.setString(counter++, application.getDesiredPosition());
            statement.setDouble(counter++, application.getDesiredSalary());
            statement.setBoolean(counter++, application.isWorkAuthorized());
            statement.setBoolean(counter++, application.isHasRelatives());
            statement.setString(counter++, application.getRelativesDetails());
            statement.setString(counter++, application.getSignature());
            statement.executeUpdate();
            connection.commit();
            resultSet = statement.getGeneratedKeys();
            if (resultSet.next()) {
                return resultSet.getInt(1);
            }
        } catch (SQLException exception) {
            if (null != connection) {
                connection.rollback();
            }
            throw exception;
        } finally {
            if (null != resultSet) {
                resultSet.close();
            }
            if (null != statement) {
                statement.close();
            }
            if (null != connection) {
                connection.close();
            }
        }
        return 0;
    }
}
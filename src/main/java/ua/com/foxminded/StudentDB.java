package ua.com.foxminded;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class StudentDB {

    Connection connection = null;
    PreparedStatement preparedStatement = null;
    ResultSet resultSet = null;
    
    public StudentDB() {
      
    }
    
    private Connection getConnection() throws SQLException{
        return ConnectionManager.getInstance().getConnection();
    }
    
    public void drop() {
        try {
            String query = "DROP TABLE IF EXISTS school.students CASCADE";
            connection = getConnection();
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (preparedStatement != null) {
                    preparedStatement.close();
                }
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }/* catch (Exception e) {
                e.printStackTrace();
            }*/
        }
    }
    
    public void create() {
        try {
            String query = "CREATE TABLE school.students"
                    + "(student_id serial PRIMARY KEY, group_id integer" + /*REFERENCES school.groups(group_id)*/ ", first_name text, last_name text)";
            connection = getConnection();
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (preparedStatement != null) {
                    preparedStatement.close();
                }
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }/* catch (Exception e) {
                e.printStackTrace();
            }*/
        }
    }
    
    public void add(Student student) {
        try {
            String query = "INSERT INTO school.students (first_name, last_name) VALUES (?, ?)";
            connection = getConnection();
            preparedStatement = connection.prepareStatement(query);
            preparedStatement.setString(1, student.getFirstName());
            preparedStatement.setString(2, student.getLastName());
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (preparedStatement != null) {
                    preparedStatement.close();
                }
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }/* catch (Exception e) {
                e.printStackTrace();
            }*/
        }
    }
    
    public void updateGroup(Student student) {
        try {
            String query = "UPDATE school.students SET group_id = ? WHERE id = ?";
            connection = getConnection();
            preparedStatement = connection.prepareStatement(query);
            preparedStatement.setInt(1, student.getGroupId());
            preparedStatement.setInt(2, student.getId());
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (preparedStatement != null) {
                    preparedStatement.close();
                }
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }/* catch (Exception e) {
                e.printStackTrace();
            }*/
        }
    }
    
    public void delete(int id) {
        try {
            String query = "DELETE FROM school.students WHERE id = ?";
            connection = getConnection();
            preparedStatement = connection.prepareStatement(query);
            preparedStatement.setInt(1, id);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (preparedStatement != null) {
                    preparedStatement.close();
                }
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }/* catch (Exception e) {
                e.printStackTrace();
            }*/
        }
    }
    
    public void selectAll() {
        try {
            String query = "SELECT * from school.students";
            connection = getConnection();
            preparedStatement = connection.prepareStatement(query);
            resultSet = preparedStatement.executeQuery();
            System.out.println(" ID |G ID|First Name|Last Name");
            System.out.println("----------------------------------");
            while (resultSet.next()) {
                System.out.printf("%-4s|%-4s|%-10s|%s %n", resultSet.getString(1), resultSet.getString(2),
                        resultSet.getString(3), resultSet.getString(4));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (preparedStatement != null) {
                    preparedStatement.close();
                }
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }/* catch (Exception e) {
                e.printStackTrace();
            }*/
        }
    }
}

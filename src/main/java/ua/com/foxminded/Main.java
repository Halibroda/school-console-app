package ua.com.foxminded;

import java.sql.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class Main {

    private static Connection connection;

    public static void main(String[] args) throws SQLException {
        Random random = new Random();
        connection = ConnectionManager.getConnection();
        System.out.println("Connected");

        StatementManager statement = new StatementManager(connection);
        statement.dropExistingTables();
        statement.createTables();
        System.out.println("Tables Created");

        List<String> courses = Arrays.asList("Math", "Biology", "History", "Psychology", "Computer Science", "Physics",
                "Chemistry", "English", "Geography", "Algebra");
        System.out.println(courses.toString());
        
        List<String> groups = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            String group = Character.toString((char) (random.nextInt(26) + 'A'))
                    + Character.toString((char) (random.nextInt(26) + 'A')) + "-" + Integer.toString(random.nextInt(10))
                    + Integer.toString(random.nextInt(10));
            groups.add(group);
            statement.insertGroup(group);
        }
        System.out.println(groups.toString());

        List<String> students = new ArrayList<>();
        List<String> firstNames = Arrays.asList("Caleb", "Grant", "Shaun", "Jamir", "Gordon", "Nicholas", "Matthias",
                "Kelton", "Grayson", "Brendan", "Fiona", "Katrina", "Jessie", "Destinee", "Maia", "Shannon", "Deja",
                "Carmen", "Carley", "Heidi");
        List<String> lastNames = Arrays.asList("Lynn", "Kaufman", "Compton", "Hunter", "Wheeler", "Rich", "Adams",
                "Ayers", "Gross", "Gillespie", "Kane", "Mcknight", "Monroe", "Lewis", "Mosley", "Anthony", "Grimes",
                "Schaefer", "Anderson", "Hodge");
        for (int i = 0; i < 200; i++) {
            students.add(firstNames.get(random.nextInt(firstNames.size())) + " " + lastNames.get(random.nextInt(lastNames.size())));
        }
        System.out.println(students.toString());
    }
}

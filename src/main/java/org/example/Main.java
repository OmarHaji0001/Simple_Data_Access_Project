package org.example;

import org.example.config.DatabaseConfig;
import org.example.dao.UserDao;
import org.flywaydb.core.Flyway;

import javax.sql.DataSource;

public class Main {

    public static void main(String[] args) {
        String url = "jdbc:postgresql://localhost:5432/training_db";
        String username = "postgres";
        String password = "0010";

        //fly migrations
        Flyway flyway = Flyway.configure()
                .dataSource(url, username, password)
                .locations("classpath:db/migration")
                .load();
        flyway.migrate();
//        System.out.println("flyway migrations completed\n");

        DataSource dataSource = DatabaseConfig.createDataSource(url, username, password);

        UserDao userDao = new UserDao(dataSource);

        userDao.insertUser("omar", "omarhaji0002@gmail.com");
        userDao.insertUser("abd", "abd@gmail.com");
        userDao.insertUser("tareq", "tareq@gmail.com");
        userDao.insertUser("zaid", "zaid@gmail.com");
        userDao.insertUser("nigga", "nigga@gmail.com");

        System.out.println("Users:");
        userDao.getAllUsers().forEach(u -> System.out.println(u));

        userDao.updateUser(1, "omero", "omarhaji0010@gmail.com");

        userDao.deleteUser(5);

        System.out.println("\n all CRUD OPs done\n");
        userDao.getAllUsers().forEach(u -> System.out.println(u));
        System.out.println("num of users after update & deletion: " + userDao.getAllUsers().size());
    }
}

package org.example.dao;

import org.example.models.User;
import org.jdbi.v3.core.Jdbi;

import javax.sql.DataSource;
import java.util.List;

public class UserDao {
    private final Jdbi jdbi;


    public UserDao(DataSource dataSource) {
        this.jdbi = Jdbi.create(dataSource);
    }

    public void insertUser(String name, String email) {
        jdbi.useHandle(handle ->
                handle.createUpdate("INSERT INTO users (name, email) VALUES (:name, :email)")
                        .bind("name", name)
                        .bind("email", email)
                        .execute()
        );
    }

    public List<User> getAllUsers() {
        return jdbi.withHandle(handle ->
                handle.createQuery("SELECT * FROM users")
                        .map((rs, ctx) -> {
                            User user = new User();
                            user.setId(rs.getInt("id"));
                            user.setName(rs.getString("name"));
                            user.setEmail(rs.getString("email"));
                            return user;
                        })
                        .list()
        );
    }

    public void updateUser(int id, String name, String email) {
        jdbi.useHandle(handle ->
                handle.createUpdate("UPDATE users SET name = :name, email = :email WHERE id = :id")
                        .bind("id", id)
                        .bind("name", name)
                        .bind("email", email)
                        .execute()
        );
    }

    public void deleteUser(int id) {
        jdbi.useHandle(handle ->
                handle.createUpdate("DELETE FROM users WHERE id = :id")
                        .bind("id", id)
                        .execute()
        );
    }
}

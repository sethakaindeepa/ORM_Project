package lk.ijse.orm_project.dao.impl;

import lk.ijse.orm_project.config.FactoryConfiguration;
import lk.ijse.orm_project.dao.custom.UserDAO;
import lk.ijse.orm_project.entity.User;
import lk.ijse.orm_project.exception.InvalidCredentialsException;
import org.hibernate.Session;
import org.hibernate.query.Query;
import org.mindrot.jbcrypt.BCrypt;

public class UserDAOImpl implements UserDAO {

    @Override
    public User validateLogin(String username,String password) throws Exception {


        Session session =FactoryConfiguration.getInstance().getSession();




        try {

            String hql =
                    "FROM User u WHERE u.username = :username";

            Query<User> query =session.createQuery(hql, User.class);


            query.setParameter("username",username);


            User user =query.uniqueResult();



            if (user == null) {

                throw new InvalidCredentialsException(
                        "Invalid username"
                );
            }


            boolean isPasswordCorrect =
                    BCrypt.checkpw(
                            password,
                            user.getPassword()
                    );


            if (!isPasswordCorrect) {

                throw new InvalidCredentialsException(
                        "Invalid password"
                );
            }

            return user;

        } finally {
            session.close();
        }
    }
}
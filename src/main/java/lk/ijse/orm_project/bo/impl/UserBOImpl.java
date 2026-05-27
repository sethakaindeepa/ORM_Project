package lk.ijse.orm_project.bo.impl;

import lk.ijse.orm_project.bo.custom.UserBO;
import lk.ijse.orm_project.dao.DAOFactory;
import lk.ijse.orm_project.dao.custom.UserDAO;
import lk.ijse.orm_project.dto.UserDTO;
import lk.ijse.orm_project.entity.User;
import lk.ijse.orm_project.exception.MissingFieldException;

public class UserBOImpl implements UserBO {

    private final UserDAO userDAO =
            (UserDAO) DAOFactory.getInstance()
                    .getDAO(DAOFactory.DAOTypes.USER);

    @Override
    public UserDTO validateLogin(String username,String password) throws Exception {

        if (username == null || username.trim().isEmpty()) {

            throw new MissingFieldException(
                    "Username is required"
            );
        }

        if (password == null || password.trim().isEmpty()) {

            throw new MissingFieldException(
                    "Password is required"
            );
        }






        User user =userDAO.validateLogin(username,password);

        if (user == null) {
            return null;
        }

        return new UserDTO(
                user.getUserId(),
                user.getUsername(),
                user.getPassword(),
                user.getRole(),
                user.getEmail(),
                user.getPhone()
        );
    }
}
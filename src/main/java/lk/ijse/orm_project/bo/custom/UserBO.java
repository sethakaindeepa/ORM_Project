package lk.ijse.orm_project.bo.custom;

import lk.ijse.orm_project.dto.UserDTO;

public interface UserBO extends SuperBO{
    public UserDTO validateLogin(String username, String password) throws Exception;
}

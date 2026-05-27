package lk.ijse.orm_project.dao.custom;

import lk.ijse.orm_project.dao.SuperDAO;
import lk.ijse.orm_project.entity.User;

public interface UserDAO extends SuperDAO {
    public  User validateLogin(String username, String password) throws Exception;



}

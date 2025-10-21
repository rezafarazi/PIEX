package com.sorapp.jowncms.jowncms.Concepts;

import com.sorapp.jowncms.jowncms.Models.city_tbl;
import com.sorapp.jowncms.jowncms.Models.file_tbl;
import com.sorapp.jowncms.jowncms.Models.users_tbl;
import com.sorapp.jowncms.jowncms.Models.userstype_tbl;

import java.util.List;

public interface IUser
{

    //Get All Users
    public List<users_tbl> GetAllUsers();

    //Get User
    public users_tbl GetUser(int id);

    //Get User Check exists by username
    public boolean GetCheckUserExist(String username,String email);
    public boolean GetCheckUserExist(String token);

    //Login User
    public users_tbl AdminLogin(String username,String password);
    public users_tbl UserLogin(String username,String password);
    public users_tbl GetUserByEmail(String email);
    public String ForgetPassword(String email);
    public boolean ForgetPasswordVerifyAndRecovery(String contoken,String VerifyCode, String password);

    //Login User
    public users_tbl LoginByToken(String token);

    //Insert
    public String SignupUserFirstStep(String username,String password,String email);
    public String SignupUserFirstStepFromAdmin(String username,String password,String email,String name,String family,String phone,String address,String city,String bio,String usertype);
    public String SignupUserSecondStep(String contoken,String first_name,String last_name,String phone);
    public boolean SignupUserThredStep(String contoken,String VerifyCode);
    public users_tbl NewUser(String name, String family, String username, String password, String LoginToken, String phone, String email, String bio, String date_time, String user_type, String status, String website, String address, String google_auth, file_tbl profile_image_file_id, city_tbl city_id,userstype_tbl user_type_id);

    //Update
    public users_tbl UpdateProfile(users_tbl new_user_data,String name,String family, String phone,String newPassword);
    public users_tbl UpdateProfile(users_tbl new_user_data,String name,String family, String phone,String newPassword,file_tbl profile_image_id);
    public users_tbl UpdateUser(users_tbl new_user_data);
    public users_tbl UpdateUser(int id,String name, String family, String username, String password, String phone, String email, String bio, String date_time, String user_type, String status, String website, String address, file_tbl profile_image_file_id, city_tbl city_id);

    //Update User BY Admin
    public users_tbl UpdateUserByAdmin(int id,String name, String family, String username, String password, String phone, String email, String bio, String date_time, String user_type, String status, String website, String address, file_tbl profile_image_file_id, city_tbl city_id , userstype_tbl usertype_id);

    //Active 2F
    public void Google2F(users_tbl user_id,String State,String Key);

    //Get Seach User
    public List<users_tbl> GetSeachUser(String seach);

}

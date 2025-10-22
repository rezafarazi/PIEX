package com.sorapp.jowncms.jowncms.Service.Users;

import com.sorapp.jowncms.jowncms.Service.Hash.HashService;
import com.sorapp.jowncms.jowncms.Models.*;
import com.sorapp.jowncms.jowncms.Concepts.IUser;
import com.sorapp.jowncms.jowncms.Service.City.City_Service;
import com.sorapp.jowncms.jowncms.Service.DateTime.DateTime;
import com.sorapp.jowncms.jowncms.Service.File.File_Service;
import com.sorapp.jowncms.jowncms.Service.KYC.KYC_Service;
import com.sorapp.jowncms.jowncms.Service.SMTP.Mail;
import com.sorapp.jowncms.jowncms.Service.UserType.UserType_Service;
import com.sorapp.jowncms.jowncms.Service.UserVerify.UserVerify_Service;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Random;

@Component
public class Users_Service implements IUser
{

    //Global variables
    @Autowired
    private SessionFactory sessionFactory;


    @Autowired
    Mail MailSender;


    public static Logger LOGGER= LoggerFactory.getLogger(Users_Service.class);


    @Override
    public List<users_tbl> GetAllUsers()
    {
        try(Session session=sessionFactory.openSession())
        {
            return session.createQuery("FROM users_tbl").list();
        }
    }



    @Override
    public users_tbl GetUser(int id)
    {
        try(Session session=sessionFactory.openSession())
        {
            return (users_tbl) session.createQuery("FROM users_tbl user WHERE user.id=:id").setParameter("id",id).list().get(0);
        }
    }

    @Override
    public boolean GetCheckUserExist(String username,String email)
    {
        try(Session session=sessionFactory.openSession())
        {
            List user = session.createQuery("FROM users_tbl user WHERE user.username LIKE :user AND user.email LIKE :email")
                    .setParameter("user",username)
                    .setParameter("email",email)
                    .list();

            return user.size() > 0;
        }
    }


    @Override
    public boolean GetCheckUserExist(String token)
    {
        try(Session session=sessionFactory.openSession())
        {
            List user = session.createQuery("FROM users_tbl user WHERE user.login_token LIKE :token")
                    .setParameter("token",token)
                    .list();

            return user.size() > 0;
        }
    }

    @Override
    public users_tbl UserLogin(String username, String password)
    {
        try
        {
            try(Session session = sessionFactory.openSession())
            {
                List<users_tbl> results = session.createQuery(
                                "FROM users_tbl user WHERE (user.username = :username OR user.email = :username) " +
                                        "AND user.password = :password AND user.user_type = 'USER'",
                                users_tbl.class)
                        .setParameter("username", username)
                        .setParameter("password", password)
                        .list();

                return results.isEmpty() ? null : results.get(0);
            }
        }
        catch (Exception e)
        {
            e.printStackTrace(); // برای دیباگ کردن
            return null;
        }
    }

    @Override
    public users_tbl GetUserByEmail(String email)
    {
        try
        {
            try(Session session=sessionFactory.openSession())
            {
                return (users_tbl) session.createQuery("FROM users_tbl user WHERE user.email LIKE :email AND user.user_type LIKE 'USER'")
                        .setParameter("email",email)
                        .list().get(0);
            }
        }
        catch (Exception e)
        {
            return null;
        }
    }

    @Override
    public String ForgetPassword(String email)
    {
        users_tbl UserData = GetUserByEmail(email);

        String NewToken=HashService.HashText(
                new Random().nextInt()+":--"+
                        new Random().nextInt()+
                        email+
                        new Random().nextInt()+
                        DateTime.GetCurrentDateTime()
        );


        //Get generate new verify code
        String VerifyCode = new Random().nextInt(10000,99999)+"";

        //Send verify email
//        System.out.println("VVVV : "+VerifyCode);
        MailSender.SendVerifyEmail(UserData.getEmail(),VerifyCode);

        //Add verify code to database
        new UserVerify_Service(sessionFactory).NewUserVerifyCode(
                HashService.HashText(VerifyCode),
                UserData
        );

        return NewToken;

    }

    @Override
    public boolean ForgetPasswordVerifyAndRecovery(String contoken,String VerifyCode, String password)
    {
        users_tbl UserData=LoginByToken(contoken);

        String NewToken=HashService.HashText(
                new Random().nextInt()+":--"+
                        new Random().nextInt()+
                        contoken+
                        new Random().nextInt()+
                        DateTime.GetCurrentDateTime()
        );

//        System.out.println("ppp:"+HashService.HashText(VerifyCode));
//        System.out.println("ttt:"+UserData.getLogin_token());
//        System.out.println("iii:"+UserData.getId());

        boolean result = new UserVerify_Service(sessionFactory).CheckVerifyCode(
                HashService.HashText(VerifyCode),
                UserData.getId()
        );

        if(result)
        {
            UserData.setPassword(HashService.HashText(password));
            UserData.setLogin_token(NewToken);
            UpdateUser(UserData);
        }

//        System.out.println("RESULT :   "+result);

        return result;
    }


    @Override
    public users_tbl AdminLogin(String username, String password)
    {
        try
        {
            try(Session session=sessionFactory.openSession())
            {
                return (users_tbl) session.createQuery("FROM users_tbl user WHERE user.username LIKE :username AND user.password LIKE :password AND user.user_type LIKE 'ADMIN'")
                        .setParameter("username",username)
                        .setParameter("password",password)
                        .list().get(0);
            }
        }
        catch (Exception e)
        {
            return null;
        }
    }

    @Override
    public users_tbl LoginByToken(String token)
    {
        try
        {
            try(Session session=sessionFactory.openSession())
            {
                return (users_tbl) session.createQuery("FROM users_tbl user WHERE user.login_token LIKE :token").setParameter("token",token).list().get(0);
            }
        }
        catch (Exception e)
        {
            return null;
        }
    }

    @Override
    public String SignupUserFirstStep(String username, String password, String email)
    {
        //Get first file
        file_tbl first_profile = new File_Service(sessionFactory).GetFirstFile();

        //Get default city
        city_tbl default_city = new City_Service(sessionFactory).GetDefaultCity();

        //Get Dafault user type
        userstype_tbl default_user = new UserType_Service(sessionFactory).GetUserType("USER");

        //Get generate login token
        String LoginToken = HashService.HashText(
                DateTime.GetCurrentDateTime()+
                        (new Random().nextInt())+
                        (new Random().nextInt())+
                        email+
                        (new Random().nextInt())+
                        password+
                        (new Random().nextInt())+
                        (new Random().nextInt())+
                        username
        );


        users_tbl NUserData = NewUser("-", "-", username,
                HashService.HashText(password), LoginToken, "-",
                email, "-", DateTime.GetCurrentDateTime(),
                "USER", "3", "-",
                "-", "",  // Added empty string for google_auth
                first_profile, default_city, default_user
        );

        //Get create KYC
        kyc_tbl KYC=new kyc_tbl();
        KYC.setUser_id(NUserData);
        KYC.setStatus("0");
        new KYC_Service(sessionFactory).AddNewKYC(KYC);

        return NUserData.getLogin_token();
    }

    @Override
    public String SignupUserFirstStepFromAdmin(String username, String password, String email, String name, String family, String phone, String address, String city, String bio, String usertype)
    {
        //Get first file
        file_tbl first_profile = new File_Service(sessionFactory).GetFirstFile();

        //Get default city
        city_tbl default_city = new City_Service(sessionFactory).GetCity(Integer.parseInt(city));

        //Get Dafault user type
        userstype_tbl default_user = new UserType_Service(sessionFactory).GetUserType(usertype);

        //Get generate login token
        String LoginToken = HashService.HashText(
                DateTime.GetCurrentDateTime()+
                        (new Random().nextInt())+
                        (new Random().nextInt())+
                        email+
                        (new Random().nextInt())+
                        password+
                        (new Random().nextInt())+
                        (new Random().nextInt())+
                        username
        );


        users_tbl NUserData = NewUser(name, family, username,
                HashService.HashText(password), LoginToken, phone,
                email, bio, DateTime.GetCurrentDateTime(),
                usertype, "1", "-",
                address, "",  // Added empty string for google_auth
                first_profile, default_city, default_user
        );

        //Get create KYC
        kyc_tbl KYC=new kyc_tbl();
        KYC.setUser_id(NUserData);
        KYC.setStatus("0");
        new KYC_Service(sessionFactory).AddNewKYC(KYC);

        return NUserData.getLogin_token();
    }

    @Override
    public String SignupUserSecondStep(String contoken, String first_name, String last_name, String phone)
    {
        String NewToken=HashService.HashText(
                new Random().nextInt()+":--"+
                new Random().nextInt()+
                contoken+
                new Random().nextInt()+
                DateTime.GetCurrentDateTime()
        );

        //Get user data
        users_tbl UserData=LoginByToken(contoken);

        UserData.setName(first_name);
        UserData.setFamily(last_name);
        UserData.setPhone(phone);
        UserData.setLogin_token(NewToken);
        UserData.setStatus("2");

        //Get Update user
        UpdateUser(UserData);

        //Get generate new verify code
        String VerifyCode = new Random().nextInt(10000,99999)+"";

        //Send verify email
//        System.out.println("VVVV : "+VerifyCode);
//        MailSender.SendSimpleEmail(UserData.getEmail(),"Verify","PIEX Verify Code is : "+VerifyCode);
        MailSender.SendVerifyEmail(UserData.getEmail(),VerifyCode);


        //Add verify code to database
        new UserVerify_Service(sessionFactory).NewUserVerifyCode(
                HashService.HashText(VerifyCode),
                UserData
        );

        return NewToken;
    }

    @Override
    public boolean SignupUserThredStep(String contoken, String VerifyCode)
    {
//        String NewToken=HashService.HashText(
//                new Random().nextInt()+"vjkbnvjkdfbk"+
//                        new Random().nextInt()+
//                        contoken+
//                        new Random().nextInt()+
//                        DateTime.GetCurrentDateTime()
//        );

        //Get user data
        users_tbl UserData=LoginByToken(contoken);

        boolean result = new UserVerify_Service(sessionFactory).CheckVerifyCode(
                HashService.HashText(VerifyCode),
                UserData.getId()
        );

        if(result)
        {
            UserData.setStatus("1");
//            UserData.setLogin_token(NewToken);
            UpdateUser(UserData);
        }

        System.out.println("RESULT :   "+result);

        return result;
    }


    @Override
    public users_tbl NewUser(String name, String family, String username, String password, String LoginToken,
                             String phone, String email, String bio, String date_time, String user_type,
                             String status, String website, String address, String google_auth,
                             file_tbl profile_image_file_id, city_tbl city_id,userstype_tbl user_type_id)
    {
        //password= HashService.HashText(password);
        //LoginToken = HashService.HashText(name+date_time+family+username+password);

        users_tbl NUser=new users_tbl(
            username,
            password,
            name,
            family,
            phone,
            email,
            bio,
            LoginToken,
            date_time,
            user_type,
            status,
            website,
            address,
            "",
            profile_image_file_id,
            city_id,
            user_type_id
        );

        try(Session session=sessionFactory.openSession())
        {
            session.beginTransaction();
            session.save(NUser);
            session.getTransaction().commit();
        }


        //Get create KYC
        kyc_tbl KYC=new kyc_tbl();
        KYC.setUser_id(NUser);
        KYC.setStatus("0");
        new KYC_Service(sessionFactory).AddNewKYC(KYC);

        return NUser;
    }

    @Override
    public users_tbl UpdateProfile(users_tbl new_user_data,String name, String family, String phone, String newPassword)
    {
        new_user_data.setName(name);
        new_user_data.setFamily(family);
        new_user_data.setPhone(phone);

        if(!newPassword.equals(""))
        {
            new_user_data.setPassword(HashService.HashText(newPassword));
        }

        UpdateUser(new_user_data);

        return new_user_data;
    }


    public users_tbl UpdateProfile(users_tbl new_user_data,String name, String family, String phone, String newPassword,file_tbl profile_image_id)
    {
        new_user_data.setName(name);
        new_user_data.setFamily(family);
        new_user_data.setPhone(phone);

        if(!newPassword.equals(""))
        {
            new_user_data.setPassword(HashService.HashText(newPassword));
        }

        if(profile_image_id != null)
        {
            new_user_data.setProfile_image_id(profile_image_id);
        }

        UpdateUser(new_user_data);

        return new_user_data;
    }

    @Override
    public users_tbl UpdateUser(users_tbl new_user_data)
    {
        try(Session session=sessionFactory.openSession())
        {
            session.beginTransaction();
            session.update(new_user_data);
            session.getTransaction().commit();
        }

        return new_user_data;
    }

    @Override
    public users_tbl UpdateUser(int id, String name, String family, String username, String password, String phone, String email, String bio, String date_time, String user_type, String status, String website, String address, file_tbl profile_image_file_id, city_tbl city_id)
    {
        users_tbl NUser=GetUser(id);

        NUser.setUsername(username);

        if(!password.equals("")) {
            password= HashService.HashText(password);
            NUser.setPassword(password);
        }

        NUser.setName(name);
        NUser.setFamily(family);
        NUser.setEmail(email);
        NUser.setBio(bio);
        NUser.setPhone(phone);
        NUser.setUser_type(user_type);
        NUser.setStatus(status);
        NUser.setWebsite(website);
        NUser.setAddress(address);
        NUser.setProfile_image_id(profile_image_file_id);
        NUser.setCity_id(city_id);

        try(Session session=sessionFactory.openSession())
        {
            session.beginTransaction();
            session.update(NUser);
            session.getTransaction().commit();
        }

        return NUser;
    }


    @Override
    public users_tbl UpdateUserByAdmin(int id, String name, String family, String username, String password, String phone, String email, String bio, String date_time, String user_type, String status, String website, String address, file_tbl profile_image_file_id, city_tbl city_id, userstype_tbl usertype_id)
    {
        users_tbl NUser=GetUser(id);

        NUser.setUsername(username);

        if(!password.equals("")) {
            password= HashService.HashText(password);
            NUser.setPassword(password);
        }

        NUser.setName(name);
        NUser.setFamily(family);
        NUser.setEmail(email);
        NUser.setBio(bio);
        NUser.setPhone(phone);
        NUser.setUser_type(user_type);
        NUser.setStatus(status);
        NUser.setWebsite(website);
        NUser.setAddress(address);
        NUser.setProfile_image_id(profile_image_file_id);
        NUser.setCity_id(city_id);
        NUser.setUser_type_id(usertype_id);
        NUser.setUser_type(usertype_id.getEn_title());

        try(Session session=sessionFactory.openSession())
        {
            session.beginTransaction();
            session.update(NUser);
            session.getTransaction().commit();
        }

        return NUser;
    }


    @Override
    public void Google2F(users_tbl user_id, String State, String Key)
    {
        users_tbl NUser=GetUser(user_id.getId());

        if(State.equals("Active"))
        {
            NUser.setGoogle_auth(Key);
        }
        else
        {
            NUser.setGoogle_auth("");
        }

        try(Session session=sessionFactory.openSession())
        {
            session.beginTransaction();
            session.update(NUser);
            session.getTransaction().commit();
        }
    }



    @Override
    public List<users_tbl> GetSeachUser(String seach)
    {
        try(Session session=sessionFactory.openSession())
        {
            return session.createQuery("FROM users_tbl users WHERE users.username LIKE :search OR users.name LIKE :search OR users.family LIKE :search")
                    .setParameter("search","%"+seach+"%")
                    .list();
        }
    }


}

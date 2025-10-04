package com.sorapp.jowncms.jowncms.Models;

import lombok.Getter;
import lombok.Setter;
import org.checkerframework.checker.signature.qual.Identifier;

import javax.annotation.Nullable;
import javax.persistence.*;

@Entity
@Table(name = "kyc_tbls")
public class kyc_tbl
{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;

    @Nullable
    String full_name;

    @Nullable
    String birth_date;

    @Nullable
    String sin;

    @Nullable
    String residential_address;

    @Nullable
    String phone;

    @Nullable
    String email;

    @Nullable
    String gender;

    String status;

    @OneToOne
    @JoinColumn(name = "user_id")
    users_tbl user_id;

    @Nullable
    @OneToOne
    @JoinColumn(name = "uvi_file")
    file_tbl uvi_file;

    @Nullable
    @OneToOne
    @JoinColumn(name = "upoa_file")
    file_tbl upoa_file;

    @OneToOne
    @JoinColumn(name = "uswi")
    file_tbl uswi_file;

    public kyc_tbl(String full_name, String birth_date, String sin, String residential_address, String phone, String email, String gender, users_tbl user_id, file_tbl uvi_file, file_tbl upoa_file, file_tbl uswi_file) {
        this.full_name = full_name;
        this.birth_date = birth_date;
        this.sin = sin;
        this.residential_address = residential_address;
        this.phone = phone;
        this.email = email;
        this.gender = gender;
        this.user_id = user_id;
        this.uvi_file = uvi_file;
        this.upoa_file = upoa_file;
        this.uswi_file = uswi_file;
    }

    public kyc_tbl(@Nullable String full_name, @Nullable String birth_date, @Nullable String sin, @Nullable String residential_address, @Nullable String phone, @Nullable String email, @Nullable String gender, String status, users_tbl user_id, @Nullable file_tbl uvi_file, @Nullable file_tbl upoa_file, file_tbl uswi_file) {
        this.full_name = full_name;
        this.birth_date = birth_date;
        this.sin = sin;
        this.residential_address = residential_address;
        this.phone = phone;
        this.email = email;
        this.gender = gender;
        this.status = status;
        this.user_id = user_id;
        this.uvi_file = uvi_file;
        this.upoa_file = upoa_file;
        this.uswi_file = uswi_file;
    }

    public kyc_tbl() {

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFull_name() {
        return full_name;
    }

    public void setFull_name(String full_name) {
        this.full_name = full_name;
    }

    public String getBirth_date() {
        return birth_date;
    }

    public void setBirth_date(String birth_date) {
        this.birth_date = birth_date;
    }

    public String getSin() {
        return sin;
    }

    public void setSin(String sin) {
        this.sin = sin;
    }

    public String getResidential_address() {
        return residential_address;
    }

    public void setResidential_address(String residential_address) {
        this.residential_address = residential_address;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public users_tbl getUser_id() {
        return user_id;
    }

    public void setUser_id(users_tbl user_id) {
        this.user_id = user_id;
    }

    public file_tbl getUvi_file() {
        return uvi_file;
    }

    public void setUvi_file(file_tbl uvi_file) {
        this.uvi_file = uvi_file;
    }

    public file_tbl getUpoa_file() {
        return upoa_file;
    }

    public void setUpoa_file(file_tbl upoa_file) {
        this.upoa_file = upoa_file;
    }

    public file_tbl getuswi_file() {
        return uswi_file;
    }

    public void setuswi_file(file_tbl uswi_file) {
        this.uswi_file = uswi_file;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}

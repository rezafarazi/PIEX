package com.sorapp.jowncms.jowncms.Repository;

import com.sorapp.jowncms.jowncms.Models.file_tbl;
import com.sorapp.jowncms.jowncms.Models.kyc_tbl;
import com.sorapp.jowncms.jowncms.Models.users_tbl;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

public interface KYC_Repo
{

    public void AddNewKYC(users_tbl user_id, String full_name, String brith_date, String sin, String ra, String phone, String email, String sex, file_tbl kycIdDoc, file_tbl kycAddressDoc, file_tbl kycSelfie);
    public void AddNewKYC(kyc_tbl KYC);

    public int CheckExistKYC(int user_id);

    public kyc_tbl GetKYC(int user_id);
    public kyc_tbl GetKYCByUserId(int user_id);

    public void UpdateKYC(kyc_tbl kyc_data);

}

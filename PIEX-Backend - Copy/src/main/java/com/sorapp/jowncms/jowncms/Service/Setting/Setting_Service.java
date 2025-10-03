package com.sorapp.jowncms.jowncms.Service.Setting;

import com.sorapp.jowncms.jowncms.Models.settings_tbl;
import com.sorapp.jowncms.jowncms.Concepts.ISetting;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.ModelAndView;

@Component
public class Setting_Service implements ISetting
{

    //Global variables
    @Autowired
    private SessionFactory sessionFactory;

    private static settings_tbl Settings;

    public static float Commission_CAD=0;
    public static float Commission_IRR=0;

    @Override
    public settings_tbl GetSetting()
    {
        if(Settings!=null)
        {
            FillComissions();
            return Settings;
        }
        try(Session session=sessionFactory.openSession())
        {
            settings_tbl result = (settings_tbl) session.createQuery("FROM settings_tbl ORDER BY id desc").list().get(0);
            Settings=result;
            FillComissions();
            return result;
        }
    }

    @Override
    public settings_tbl NewSetting(String parametrs, String discountall)
    {
        settings_tbl settings_tbl=new settings_tbl();

        settings_tbl.setDiscountall(discountall);
        settings_tbl.setParametrs(parametrs);

        try(Session session=sessionFactory.openSession())
        {
            session.beginTransaction();
            session.save(settings_tbl);
            session.getTransaction().commit();
        }

        Settings = settings_tbl;
        FillComissions();

        return settings_tbl;
    }


    private void FillComissions()
    {
        try {
            JSONObject jsonObject = new JSONObject(Settings.getParametrs());

            float commission_cad = 0;
            float commission_irr = 0;
            try {
                commission_cad = Float.parseFloat(jsonObject.get("commission_cad").toString());
                commission_irr = Float.parseFloat(jsonObject.get("commission_irr").toString());
            } catch (Exception e) {
                System.out.println("E : " + e.getMessage());
            }

            Commission_CAD = commission_cad;
            Commission_IRR = commission_irr;
        }
        catch (Exception e)
        {

        }
    }


    public static float convertCurrency(float amount, String fromCurrency, String toCurrency, float cadExchangeRate) {
        // Validate input
        if (amount < 0) {
            throw new IllegalArgumentException("Amount must be a positive number");
        }

        if (cadExchangeRate <= 0) {
            throw new IllegalArgumentException("Exchange rate must be a positive number");
        }

        if (!("CAD".equals(fromCurrency) || "IRR".equals(fromCurrency)) ||
                !("CAD".equals(toCurrency) || "IRR".equals(toCurrency))) {
            throw new IllegalArgumentException("Only CAD and IRR currencies are supported");
        }

        // If same currency, return same amount
        if (fromCurrency.equals(toCurrency)) {
            return amount;
        }

        // Convert CAD to IRR
        if ("CAD".equals(fromCurrency) && "IRR".equals(toCurrency)) {
            return amount * cadExchangeRate;
        }

        // Convert IRR to CAD
        if ("IRR".equals(fromCurrency) && "CAD".equals(toCurrency)) {
            return amount / cadExchangeRate;
        }

        // This line should never be reached due to validation above
        throw new IllegalArgumentException("Conversion not supported");
    }


}

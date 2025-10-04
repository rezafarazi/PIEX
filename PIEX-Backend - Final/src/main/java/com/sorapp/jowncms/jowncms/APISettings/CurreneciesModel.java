package com.sorapp.jowncms.jowncms.APISettings;

import lombok.Getter;
import lombok.Setter;
import org.json.JSONObject;

@Getter
@Setter
public class CurreneciesModel
{
    CurrenecyModel usd;
    CurrenecyModel eur;
    CurrenecyModel aed;
    CurrenecyModel tryy;
    CurrenecyModel gbp;
    CurrenecyModel cny;
    CurrenecyModel cad;
    CurrenecyModel aud;
    CurrenecyModel rub;
    CurrenecyModel iqd;
    CurrenecyModel myr;
    CurrenecyModel gel;
    CurrenecyModel azn;
    CurrenecyModel amd;
    CurrenecyModel thb;
    CurrenecyModel omr;
    CurrenecyModel inr;
    CurrenecyModel pkr;
    CurrenecyModel jpy;
    CurrenecyModel sar;
    CurrenecyModel afn;
    CurrenecyModel sek;
    CurrenecyModel chf;
    CurrenecyModel qar;
    CurrenecyModel krw;
    CurrenecyModel nok;
    CurrenecyModel nzd;
    CurrenecyModel sgd;
    CurrenecyModel hkd;
    CurrenecyModel kwd;
    CurrenecyModel dkk;
    CurrenecyModel bhd;
    CurrenecyModel tjs;
    CurrenecyModel tmt;
    CurrenecyModel kgs;
    CurrenecyModel syp;
    CurrenecyModel brl;
    CurrenecyModel ars;

    public CurreneciesModel(String InputData)
    {
        JSONObject INPJ = new JSONObject(InputData);

        this.usd = new CurrenecyModel(INPJ.getJSONObject("usd"));
        this.eur = new CurrenecyModel(INPJ.getJSONObject("eur"));
        this.aed = new CurrenecyModel(INPJ.getJSONObject("aed"));
        this.tryy = new CurrenecyModel(INPJ.getJSONObject("try"));
        this.gbp = new CurrenecyModel(INPJ.getJSONObject("gbp"));
        this.cny = new CurrenecyModel(INPJ.getJSONObject("cny"));
        this.cad = new CurrenecyModel(INPJ.getJSONObject("cad"));
        this.aud = new CurrenecyModel(INPJ.getJSONObject("aud"));
        this.rub = new CurrenecyModel(INPJ.getJSONObject("rub"));
        this.iqd = new CurrenecyModel(INPJ.getJSONObject("iqd"));
        this.myr = new CurrenecyModel(INPJ.getJSONObject("myr"));
        this.gel = new CurrenecyModel(INPJ.getJSONObject("gel"));
        this.azn = new CurrenecyModel(INPJ.getJSONObject("azn"));
        this.amd = new CurrenecyModel(INPJ.getJSONObject("amd"));
        this.thb = new CurrenecyModel(INPJ.getJSONObject("thb"));
        this.omr = new CurrenecyModel(INPJ.getJSONObject("omr"));
        this.inr = new CurrenecyModel(INPJ.getJSONObject("inr"));
        this.pkr = new CurrenecyModel(INPJ.getJSONObject("pkr"));
        this.jpy = new CurrenecyModel(INPJ.getJSONObject("jpy"));
        this.sar = new CurrenecyModel(INPJ.getJSONObject("sar"));
        this.afn = new CurrenecyModel(INPJ.getJSONObject("afn"));
        this.sek = new CurrenecyModel(INPJ.getJSONObject("sek"));
        this.chf = new CurrenecyModel(INPJ.getJSONObject("chf"));
        this.qar = new CurrenecyModel(INPJ.getJSONObject("qar"));
        this.krw = new CurrenecyModel(INPJ.getJSONObject("krw"));
        this.nok = new CurrenecyModel(INPJ.getJSONObject("nok"));
        this.nzd = new CurrenecyModel(INPJ.getJSONObject("nzd"));
        this.sgd = new CurrenecyModel(INPJ.getJSONObject("sgd"));
        this.hkd = new CurrenecyModel(INPJ.getJSONObject("hkd"));
        this.kwd = new CurrenecyModel(INPJ.getJSONObject("kwd"));
        this.dkk = new CurrenecyModel(INPJ.getJSONObject("dkk"));
        this.bhd = new CurrenecyModel(INPJ.getJSONObject("bhd"));
        this.tjs = new CurrenecyModel(INPJ.getJSONObject("tjs"));
        this.tmt = new CurrenecyModel(INPJ.getJSONObject("tmt"));
        this.kgs = new CurrenecyModel(INPJ.getJSONObject("kgs"));
        this.syp = new CurrenecyModel(INPJ.getJSONObject("syp"));
        this.brl = new CurrenecyModel(INPJ.getJSONObject("brl"));
        this.ars = new CurrenecyModel(INPJ.getJSONObject("ars"));
    }

}

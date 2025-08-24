package com.sorapp.jowncms.jowncms.Concept;

import org.json.JSONObject;

public class Currencies_Concept {

    float USD;
    float AFN;
    float AED;
    float ALL;
    float AMD;
    float ANG;
    float AOA;
    float ARS;
    float AUD;
    float AWG;
    float AZN;
    float BAM;
    float BBD;
    float BGN;
    float BHD;
    float BIF;
    float BMD;
    float BOB;
    float BRL;
    float BSD;
    float BWP;
    float BYN;
    float BZD;
    float CDF;
    float CHF;
    float CLP;
    float CNY;
    float COP;
    float CRC;
    float CUP;
    float CZK;
    float DJF;
    float DKK;
    float DOP;
    float DZD;
    float EGP;
    float ERN;
    float ETB;
    float EUR;
    float FJD;
    float FKP;
    float FOK;
    float GBP;
    float GEL;
    float GGP;
    float GHS;
    float GIP;
    float GMD;
    float GNF;
    float GTQ;
    float GYD;
    float HKD;
    float HNL;
    float HRK;
    float HTG;
    float HUF;
    float IDR;
    float ILS;
    float IMP;
    float INR;
    float IQD;
    float IRR;
    float ISK;
    float JEP;
    float JMD;
    float JOD;
    float JPY;
    float KES;
    float KGS;
    float KHR;
    float KID;
    float KMF;
    float KRW;
    float KWD;
    float KYD;
    float KZT;
    float LAK;
    float LBP;
    float LKR;
    float LRD;
    float LSL;
    float LYD;
    float MAD;
    float MDL;
    float MGA;
    float MKD;
    float MMK;
    float MNT;
    float MOP;
    float MRU;
    float MUR;
    float MVR;
    float MWK;
    float MXN;
    float MYR;
    float MZN;
    float NAD;
    float NGN;
    float NIO;
    float NOK;
    float NPR;
    float NZD;
    float OMR;
    float PAB;

    float PGK;
    float PHP;
    float PKR;
    float PLN;
    float PYG;
    float QAR;
    float RON;
    float RSD;
    float RUB;
    float RWF;
    float SAR;
    float SBD;
    float SCR;
    float SDG;
    float SEK;
    float SGD;
    float SHP;
    float SLE;
    float SLL;
    float SOS;
    float SRD;
    float SSP;
    float STN;
    float SYP;
    float SZL;
    float THB;
    float TJS;
    float TMT;
    float TND;
    float TOP;
    float TRY;
    float TTD;
    float TVD;
    float TWD;
    float TZS;
    float UAH;
    float UGX;
    float UYU;
    float UZS;
    float VES;
    float VND;
    float VUV;
    float WST;
    float XAF;
    float XCD;
    float XCG;
    float XDR;
    float XOF;
    float XPF;
    float YER;
    float ZAR;
    float ZMW;
    float ZWL;

    public Currencies_Concept(JSONObject DATA)
    {
        this.USD = Float.parseFloat(DATA.get("USD").toString());
        this.AFN = Float.parseFloat(DATA.get("AFN").toString());
        this.AED = Float.parseFloat(DATA.get("AED").toString());
        this.ALL = Float.parseFloat(DATA.get("ALL").toString());
        this.AMD = Float.parseFloat(DATA.get("AMD").toString());
        this.ANG = Float.parseFloat(DATA.get("ANG").toString());
        this.AOA = Float.parseFloat(DATA.get("AOA").toString());
        this.ARS = Float.parseFloat(DATA.get("ARS").toString());
        this.AUD = Float.parseFloat(DATA.get("AUD").toString());
        this.AWG = Float.parseFloat(DATA.get("AWG").toString());
        this.AZN = Float.parseFloat(DATA.get("AZN").toString());
        this.BAM = Float.parseFloat(DATA.get("BAM").toString());
        this.BBD = Float.parseFloat(DATA.get("BBD").toString());
        this.BGN = Float.parseFloat(DATA.get("BGN").toString());
        this.BHD = Float.parseFloat(DATA.get("BHD").toString());
        this.BIF = Float.parseFloat(DATA.get("BIF").toString());
        this.BMD = Float.parseFloat(DATA.get("BMD").toString());
        this.BOB = Float.parseFloat(DATA.get("BOB").toString());
        this.BRL = Float.parseFloat(DATA.get("BRL").toString());
        this.BSD = Float.parseFloat(DATA.get("BSD").toString());
        this.BWP = Float.parseFloat(DATA.get("BWP").toString());
        this.BYN = Float.parseFloat(DATA.get("BYN").toString());
        this.BZD = Float.parseFloat(DATA.get("BZD").toString());
        this.CDF = Float.parseFloat(DATA.get("CDF").toString());
        this.CHF = Float.parseFloat(DATA.get("CHF").toString());
        this.CLP = Float.parseFloat(DATA.get("CLP").toString());
        this.CNY = Float.parseFloat(DATA.get("CNY").toString());
        this.COP = Float.parseFloat(DATA.get("COP").toString());
        this.CRC = Float.parseFloat(DATA.get("CRC").toString());
        this.CUP = Float.parseFloat(DATA.get("CUP").toString());
        this.CZK = Float.parseFloat(DATA.get("CZK").toString());
        this.DJF = Float.parseFloat(DATA.get("DJF").toString());
        this.DKK = Float.parseFloat(DATA.get("DKK").toString());
        this.DOP = Float.parseFloat(DATA.get("DOP").toString());
        this.DZD = Float.parseFloat(DATA.get("DZD").toString());
        this.EGP = Float.parseFloat(DATA.get("EGP").toString());
        this.ERN = Float.parseFloat(DATA.get("ERN").toString());
        this.ETB = Float.parseFloat(DATA.get("ETB").toString());
        this.EUR = Float.parseFloat(DATA.get("EUR").toString());
        this.FJD = Float.parseFloat(DATA.get("FJD").toString());
        this.FKP = Float.parseFloat(DATA.get("FKP").toString());
        this.FOK = Float.parseFloat(DATA.get("FOK").toString());
        this.GBP = Float.parseFloat(DATA.get("GBP").toString());
        this.GEL = Float.parseFloat(DATA.get("GEL").toString());
        this.GGP = Float.parseFloat(DATA.get("GGP").toString());
        this.GHS = Float.parseFloat(DATA.get("GHS").toString());
        this.GIP = Float.parseFloat(DATA.get("GIP").toString());
        this.GMD = Float.parseFloat(DATA.get("GMD").toString());
        this.GNF = Float.parseFloat(DATA.get("GNF").toString());
        this.GTQ = Float.parseFloat(DATA.get("GTQ").toString());
        this.GYD = Float.parseFloat(DATA.get("GYD").toString());
        this.HKD = Float.parseFloat(DATA.get("HKD").toString());
        this.HNL = Float.parseFloat(DATA.get("HNL").toString());
        this.HRK = Float.parseFloat(DATA.get("HRK").toString());
        this.HTG = Float.parseFloat(DATA.get("HTG").toString());
        this.HUF = Float.parseFloat(DATA.get("HUF").toString());
        this.IDR = Float.parseFloat(DATA.get("IDR").toString());
        this.ILS = Float.parseFloat(DATA.get("ILS").toString());
        this.IMP = Float.parseFloat(DATA.get("IMP").toString());
        this.INR = Float.parseFloat(DATA.get("INR").toString());
        this.IQD = Float.parseFloat(DATA.get("IQD").toString());
        this.IRR = Float.parseFloat(DATA.get("IRR").toString());
        this.ISK = Float.parseFloat(DATA.get("ISK").toString());
        this.JEP = Float.parseFloat(DATA.get("JEP").toString());
        this.JMD = Float.parseFloat(DATA.get("JMD").toString());
        this.JOD = Float.parseFloat(DATA.get("JOD").toString());
        this.JPY = Float.parseFloat(DATA.get("JPY").toString());
        this.KES = Float.parseFloat(DATA.get("KES").toString());
        this.KGS = Float.parseFloat(DATA.get("KGS").toString());
        this.KHR = Float.parseFloat(DATA.get("KHR").toString());
        this.KID = Float.parseFloat(DATA.get("KID").toString());
        this.KMF = Float.parseFloat(DATA.get("KMF").toString());
        this.KRW = Float.parseFloat(DATA.get("KRW").toString());
        this.KWD = Float.parseFloat(DATA.get("KWD").toString());
        this.KYD = Float.parseFloat(DATA.get("KYD").toString());
        this.KZT = Float.parseFloat(DATA.get("KZT").toString());
        this.LAK = Float.parseFloat(DATA.get("LAK").toString());
        this.LBP = Float.parseFloat(DATA.get("LBP").toString());
        this.LKR = Float.parseFloat(DATA.get("LKR").toString());
        this.LRD = Float.parseFloat(DATA.get("LRD").toString());
        this.LSL = Float.parseFloat(DATA.get("LSL").toString());
        this.LYD = Float.parseFloat(DATA.get("LYD").toString());
        this.MAD = Float.parseFloat(DATA.get("MAD").toString());
        this.MDL = Float.parseFloat(DATA.get("MDL").toString());
        this.MGA = Float.parseFloat(DATA.get("MGA").toString());
        this.MKD = Float.parseFloat(DATA.get("MKD").toString());
        this.MMK = Float.parseFloat(DATA.get("MMK").toString());
        this.MNT = Float.parseFloat(DATA.get("MNT").toString());
        this.MOP = Float.parseFloat(DATA.get("MOP").toString());
        this.MRU = Float.parseFloat(DATA.get("MRU").toString());
        this.MUR = Float.parseFloat(DATA.get("MUR").toString());
        this.MVR = Float.parseFloat(DATA.get("MVR").toString());
        this.MWK = Float.parseFloat(DATA.get("MWK").toString());
        this.MXN = Float.parseFloat(DATA.get("MXN").toString());
        this.MYR = Float.parseFloat(DATA.get("MYR").toString());
        this.MZN = Float.parseFloat(DATA.get("MZN").toString());
        this.NAD = Float.parseFloat(DATA.get("NAD").toString());
        this.NGN = Float.parseFloat(DATA.get("NGN").toString());
        this.NIO = Float.parseFloat(DATA.get("NIO").toString());
        this.NOK = Float.parseFloat(DATA.get("NOK").toString());
        this.NPR = Float.parseFloat(DATA.get("NPR").toString());
        this.NZD = Float.parseFloat(DATA.get("NZD").toString());
        this.OMR = Float.parseFloat(DATA.get("OMR").toString());
        this.PAB = Float.parseFloat(DATA.get("PAB").toString());
        this.PGK = Float.parseFloat(DATA.get("PGK").toString());
        this.PHP = Float.parseFloat(DATA.get("PHP").toString());
        this.PKR = Float.parseFloat(DATA.get("PKR").toString());
        this.PLN = Float.parseFloat(DATA.get("PLN").toString());
        this.PYG = Float.parseFloat(DATA.get("PYG").toString());
        this.QAR = Float.parseFloat(DATA.get("QAR").toString());
        this.RON = Float.parseFloat(DATA.get("RON").toString());
        this.RSD = Float.parseFloat(DATA.get("RSD").toString());
        this.RUB = Float.parseFloat(DATA.get("RUB").toString());
        this.RWF = Float.parseFloat(DATA.get("RWF").toString());
        this.SAR = Float.parseFloat(DATA.get("SAR").toString());
        this.SBD = Float.parseFloat(DATA.get("SBD").toString());
        this.SCR = Float.parseFloat(DATA.get("SCR").toString());
        this.SDG = Float.parseFloat(DATA.get("SDG").toString());
        this.SEK = Float.parseFloat(DATA.get("SEK").toString());
        this.SGD = Float.parseFloat(DATA.get("SGD").toString());
        this.SHP = Float.parseFloat(DATA.get("SHP").toString());
        this.SLE = Float.parseFloat(DATA.get("SLE").toString());
        this.SLL = Float.parseFloat(DATA.get("SLL").toString());
        this.SOS = Float.parseFloat(DATA.get("SOS").toString());
        this.SRD = Float.parseFloat(DATA.get("SRD").toString());
        this.SSP = Float.parseFloat(DATA.get("SSP").toString());
        this.STN = Float.parseFloat(DATA.get("STN").toString());
        this.SYP = Float.parseFloat(DATA.get("SYP").toString());
        this.SZL = Float.parseFloat(DATA.get("SZL").toString());
        this.THB = Float.parseFloat(DATA.get("THB").toString());
        this.TJS = Float.parseFloat(DATA.get("TJS").toString());
        this.TMT = Float.parseFloat(DATA.get("TMT").toString());
        this.TND = Float.parseFloat(DATA.get("TND").toString());
        this.TOP = Float.parseFloat(DATA.get("TOP").toString());
        this.TRY = Float.parseFloat(DATA.get("TRY").toString());
        this.TTD = Float.parseFloat(DATA.get("TTD").toString());
        this.TVD = Float.parseFloat(DATA.get("TVD").toString());
        this.TWD = Float.parseFloat(DATA.get("TWD").toString());
        this.TZS = Float.parseFloat(DATA.get("TZS").toString());
        this.UAH = Float.parseFloat(DATA.get("UAH").toString());
        this.UGX = Float.parseFloat(DATA.get("UGX").toString());
        this.UYU = Float.parseFloat(DATA.get("UYU").toString());
        this.UZS = Float.parseFloat(DATA.get("UZS").toString());
        this.VES = Float.parseFloat(DATA.get("VES").toString());
        this.VND = Float.parseFloat(DATA.get("VND").toString());
        this.VUV = Float.parseFloat(DATA.get("VUV").toString());
        this.WST = Float.parseFloat(DATA.get("WST").toString());
        this.XAF = Float.parseFloat(DATA.get("XAF").toString());
        this.XCD = Float.parseFloat(DATA.get("XCD").toString());
        this.XCG = Float.parseFloat(DATA.get("XCG").toString());
        this.XDR = Float.parseFloat(DATA.get("XDR").toString());
        this.XOF = Float.parseFloat(DATA.get("XOF").toString());
        this.XPF = Float.parseFloat(DATA.get("XPF").toString());
        this.YER = Float.parseFloat(DATA.get("YER").toString());
        this.ZAR = Float.parseFloat(DATA.get("ZAR").toString());
        this.ZMW = Float.parseFloat(DATA.get("ZMW").toString());
        this.ZWL = Float.parseFloat(DATA.get("ZWL").toString());
    }



    public Currencies_Concept(String DataString)
    {
        JSONObject DATA = new JSONObject(DataString);

        this.USD = Float.parseFloat(DATA.get("USD").toString());
        this.AFN = Float.parseFloat(DATA.get("AFN").toString());
        this.ALL = Float.parseFloat(DATA.get("ALL").toString());
        this.AMD = Float.parseFloat(DATA.get("AMD").toString());
        this.ANG = Float.parseFloat(DATA.get("ANG").toString());
        this.AOA = Float.parseFloat(DATA.get("AOA").toString());
        this.ARS = Float.parseFloat(DATA.get("ARS").toString());
        this.AED = Float.parseFloat(DATA.get("AED").toString());
        this.AUD = Float.parseFloat(DATA.get("AUD").toString());
        this.AWG = Float.parseFloat(DATA.get("AWG").toString());
        this.AZN = Float.parseFloat(DATA.get("AZN").toString());
        this.BAM = Float.parseFloat(DATA.get("BAM").toString());
        this.BBD = Float.parseFloat(DATA.get("BBD").toString());
        this.BGN = Float.parseFloat(DATA.get("BGN").toString());
        this.BHD = Float.parseFloat(DATA.get("BHD").toString());
        this.BIF = Float.parseFloat(DATA.get("BIF").toString());
        this.BMD = Float.parseFloat(DATA.get("BMD").toString());
        this.BOB = Float.parseFloat(DATA.get("BOB").toString());
        this.BRL = Float.parseFloat(DATA.get("BRL").toString());
        this.BSD = Float.parseFloat(DATA.get("BSD").toString());
        this.BWP = Float.parseFloat(DATA.get("BWP").toString());
        this.BYN = Float.parseFloat(DATA.get("BYN").toString());
        this.BZD = Float.parseFloat(DATA.get("BZD").toString());
        this.CDF = Float.parseFloat(DATA.get("CDF").toString());
        this.CHF = Float.parseFloat(DATA.get("CHF").toString());
        this.CLP = Float.parseFloat(DATA.get("CLP").toString());
        this.CNY = Float.parseFloat(DATA.get("CNY").toString());
        this.COP = Float.parseFloat(DATA.get("COP").toString());
        this.CRC = Float.parseFloat(DATA.get("CRC").toString());
        this.CUP = Float.parseFloat(DATA.get("CUP").toString());
        this.CZK = Float.parseFloat(DATA.get("CZK").toString());
        this.DJF = Float.parseFloat(DATA.get("DJF").toString());
        this.DKK = Float.parseFloat(DATA.get("DKK").toString());
        this.DOP = Float.parseFloat(DATA.get("DOP").toString());
        this.DZD = Float.parseFloat(DATA.get("DZD").toString());
        this.EGP = Float.parseFloat(DATA.get("EGP").toString());
        this.ERN = Float.parseFloat(DATA.get("ERN").toString());
        this.ETB = Float.parseFloat(DATA.get("ETB").toString());
        this.EUR = Float.parseFloat(DATA.get("EUR").toString());
        this.FJD = Float.parseFloat(DATA.get("FJD").toString());
        this.FKP = Float.parseFloat(DATA.get("FKP").toString());
        this.FOK = Float.parseFloat(DATA.get("FOK").toString());
        this.GBP = Float.parseFloat(DATA.get("GBP").toString());
        this.GEL = Float.parseFloat(DATA.get("GEL").toString());
        this.GGP = Float.parseFloat(DATA.get("GGP").toString());
        this.GHS = Float.parseFloat(DATA.get("GHS").toString());
        this.GIP = Float.parseFloat(DATA.get("GIP").toString());
        this.GMD = Float.parseFloat(DATA.get("GMD").toString());
        this.GNF = Float.parseFloat(DATA.get("GNF").toString());
        this.GTQ = Float.parseFloat(DATA.get("GTQ").toString());
        this.GYD = Float.parseFloat(DATA.get("GYD").toString());
        this.HKD = Float.parseFloat(DATA.get("HKD").toString());
        this.HNL = Float.parseFloat(DATA.get("HNL").toString());
        this.HRK = Float.parseFloat(DATA.get("HRK").toString());
        this.HTG = Float.parseFloat(DATA.get("HTG").toString());
        this.HUF = Float.parseFloat(DATA.get("HUF").toString());
        this.IDR = Float.parseFloat(DATA.get("IDR").toString());
        this.ILS = Float.parseFloat(DATA.get("ILS").toString());
        this.IMP = Float.parseFloat(DATA.get("IMP").toString());
        this.INR = Float.parseFloat(DATA.get("INR").toString());
        this.IQD = Float.parseFloat(DATA.get("IQD").toString());
        this.IRR = Float.parseFloat(DATA.get("IRR").toString());
        this.ISK = Float.parseFloat(DATA.get("ISK").toString());
        this.JEP = Float.parseFloat(DATA.get("JEP").toString());
        this.JMD = Float.parseFloat(DATA.get("JMD").toString());
        this.JOD = Float.parseFloat(DATA.get("JOD").toString());
        this.JPY = Float.parseFloat(DATA.get("JPY").toString());
        this.KES = Float.parseFloat(DATA.get("KES").toString());
        this.KGS = Float.parseFloat(DATA.get("KGS").toString());
        this.KHR = Float.parseFloat(DATA.get("KHR").toString());
        this.KID = Float.parseFloat(DATA.get("KID").toString());
        this.KMF = Float.parseFloat(DATA.get("KMF").toString());
        this.KRW = Float.parseFloat(DATA.get("KRW").toString());
        this.KWD = Float.parseFloat(DATA.get("KWD").toString());
        this.KYD = Float.parseFloat(DATA.get("KYD").toString());
        this.KZT = Float.parseFloat(DATA.get("KZT").toString());
        this.LAK = Float.parseFloat(DATA.get("LAK").toString());
        this.LBP = Float.parseFloat(DATA.get("LBP").toString());
        this.LKR = Float.parseFloat(DATA.get("LKR").toString());
        this.LRD = Float.parseFloat(DATA.get("LRD").toString());
        this.LSL = Float.parseFloat(DATA.get("LSL").toString());
        this.LYD = Float.parseFloat(DATA.get("LYD").toString());
        this.MAD = Float.parseFloat(DATA.get("MAD").toString());
        this.MDL = Float.parseFloat(DATA.get("MDL").toString());
        this.MGA = Float.parseFloat(DATA.get("MGA").toString());
        this.MKD = Float.parseFloat(DATA.get("MKD").toString());
        this.MMK = Float.parseFloat(DATA.get("MMK").toString());
        this.MNT = Float.parseFloat(DATA.get("MNT").toString());
        this.MOP = Float.parseFloat(DATA.get("MOP").toString());
        this.MRU = Float.parseFloat(DATA.get("MRU").toString());
        this.MUR = Float.parseFloat(DATA.get("MUR").toString());
        this.MVR = Float.parseFloat(DATA.get("MVR").toString());
        this.MWK = Float.parseFloat(DATA.get("MWK").toString());
        this.MXN = Float.parseFloat(DATA.get("MXN").toString());
        this.MYR = Float.parseFloat(DATA.get("MYR").toString());
        this.MZN = Float.parseFloat(DATA.get("MZN").toString());
        this.NAD = Float.parseFloat(DATA.get("NAD").toString());
        this.NGN = Float.parseFloat(DATA.get("NGN").toString());
        this.NIO = Float.parseFloat(DATA.get("NIO").toString());
        this.NOK = Float.parseFloat(DATA.get("NOK").toString());
        this.NPR = Float.parseFloat(DATA.get("NPR").toString());
        this.NZD = Float.parseFloat(DATA.get("NZD").toString());
        this.OMR = Float.parseFloat(DATA.get("OMR").toString());
        this.PAB = Float.parseFloat(DATA.get("PAB").toString());
        this.PGK = Float.parseFloat(DATA.get("PGK").toString());
        this.PHP = Float.parseFloat(DATA.get("PHP").toString());
        this.PKR = Float.parseFloat(DATA.get("PKR").toString());
        this.PLN = Float.parseFloat(DATA.get("PLN").toString());
        this.PYG = Float.parseFloat(DATA.get("PYG").toString());
        this.QAR = Float.parseFloat(DATA.get("QAR").toString());
        this.RON = Float.parseFloat(DATA.get("RON").toString());
        this.RSD = Float.parseFloat(DATA.get("RSD").toString());
        this.RUB = Float.parseFloat(DATA.get("RUB").toString());
        this.RWF = Float.parseFloat(DATA.get("RWF").toString());
        this.SAR = Float.parseFloat(DATA.get("SAR").toString());
        this.SBD = Float.parseFloat(DATA.get("SBD").toString());
        this.SCR = Float.parseFloat(DATA.get("SCR").toString());
        this.SDG = Float.parseFloat(DATA.get("SDG").toString());
        this.SEK = Float.parseFloat(DATA.get("SEK").toString());
        this.SGD = Float.parseFloat(DATA.get("SGD").toString());
        this.SHP = Float.parseFloat(DATA.get("SHP").toString());
        this.SLE = Float.parseFloat(DATA.get("SLE").toString());
        this.SLL = Float.parseFloat(DATA.get("SLL").toString());
        this.SOS = Float.parseFloat(DATA.get("SOS").toString());
        this.SRD = Float.parseFloat(DATA.get("SRD").toString());
        this.SSP = Float.parseFloat(DATA.get("SSP").toString());
        this.STN = Float.parseFloat(DATA.get("STN").toString());
        this.SYP = Float.parseFloat(DATA.get("SYP").toString());
        this.SZL = Float.parseFloat(DATA.get("SZL").toString());
        this.THB = Float.parseFloat(DATA.get("THB").toString());
        this.TJS = Float.parseFloat(DATA.get("TJS").toString());
        this.TMT = Float.parseFloat(DATA.get("TMT").toString());
        this.TND = Float.parseFloat(DATA.get("TND").toString());
        this.TOP = Float.parseFloat(DATA.get("TOP").toString());
        this.TRY = Float.parseFloat(DATA.get("TRY").toString());
        this.TTD = Float.parseFloat(DATA.get("TTD").toString());
        this.TVD = Float.parseFloat(DATA.get("TVD").toString());
        this.TWD = Float.parseFloat(DATA.get("TWD").toString());
        this.TZS = Float.parseFloat(DATA.get("TZS").toString());
        this.UAH = Float.parseFloat(DATA.get("UAH").toString());
        this.UGX = Float.parseFloat(DATA.get("UGX").toString());
        this.UYU = Float.parseFloat(DATA.get("UYU").toString());
        this.UZS = Float.parseFloat(DATA.get("UZS").toString());
        this.VES = Float.parseFloat(DATA.get("VES").toString());
        this.VND = Float.parseFloat(DATA.get("VND").toString());
        this.VUV = Float.parseFloat(DATA.get("VUV").toString());
        this.WST = Float.parseFloat(DATA.get("WST").toString());
        this.XAF = Float.parseFloat(DATA.get("XAF").toString());
        this.XCD = Float.parseFloat(DATA.get("XCD").toString());
        this.XCG = Float.parseFloat(DATA.get("XCG").toString());
        this.XDR = Float.parseFloat(DATA.get("XDR").toString());
        this.XOF = Float.parseFloat(DATA.get("XOF").toString());
        this.XPF = Float.parseFloat(DATA.get("XPF").toString());
        this.YER = Float.parseFloat(DATA.get("YER").toString());
        this.ZAR = Float.parseFloat(DATA.get("ZAR").toString());
        this.ZMW = Float.parseFloat(DATA.get("ZMW").toString());
        this.ZWL = Float.parseFloat(DATA.get("ZWL").toString());
    }

    public Currencies_Concept(float USD,float AED,float AFN, float ALL, float AMD, float ANG, float AOA, float ARS, float AUD, float AWG, float AZN, float BAM, float BBD, float BGN, float BHD, float BIF, float BMD, float BOB, float BRL, float BSD, float BWP, float BYN, float BZD, float CDF, float CHF, float CLP, float CNY, float COP, float CRC, float CUP, float CZK, float DJF, float DKK, float DOP, float DZD, float EGP, float ERN, float ETB, float EUR, float FJD, float FKP, float FOK, float GBP, float GEL, float GGP, float GHS, float GIP, float GMD, float GNF, float GTQ, float GYD, float HKD, float HNL, float HRK, float HTG, float HUF, float IDR, float ILS, float IMP, float INR, float IQD, float IRR, float ISK, float JEP, float JMD, float JOD, float JPY, float KES, float KGS, float KHR, float KID, float KMF, float KRW, float KWD, float KYD, float KZT, float LAK, float LBP, float LKR, float LRD, float LSL, float LYD, float MAD, float MDL, float MGA, float MKD, float MMK, float MNT, float MOP, float MRU, float MUR, float MVR, float MWK, float MXN, float MYR, float MZN, float NAD, float NGN, float NIO, float NOK, float NPR, float NZD, float OMR, float PAB, float PGK, float PHP, float PKR, float PLN, float PYG, float QAR, float RON, float RSD, float RUB, float RWF, float SAR, float SBD, float SCR, float SDG, float SEK, float SGD, float SHP, float SLE, float SLL, float SOS, float SRD, float SSP, float STN, float SYP, float SZL, float THB, float TJS, float TMT, float TND, float TOP, float TRY, float TTD, float TVD, float TWD, float TZS, float UAH, float UGX, float UYU, float UZS, float VES, float VND, float VUV, float WST, float XAF, float XCD, float XCG, float XDR, float XOF, float XPF, float YER, float ZAR, float ZMW, float ZWL) {
        this.USD = USD;
        this.AED = AED;
        this.AFN = AFN;
        this.ALL = ALL;
        this.AMD = AMD;
        this.ANG = ANG;
        this.AOA = AOA;
        this.ARS = ARS;
        this.AUD = AUD;
        this.AWG = AWG;
        this.AZN = AZN;
        this.BAM = BAM;
        this.BBD = BBD;
        this.BGN = BGN;
        this.BHD = BHD;
        this.BIF = BIF;
        this.BMD = BMD;
        this.BOB = BOB;
        this.BRL = BRL;
        this.BSD = BSD;
        this.BWP = BWP;
        this.BYN = BYN;
        this.BZD = BZD;
        this.CDF = CDF;
        this.CHF = CHF;
        this.CLP = CLP;
        this.CNY = CNY;
        this.COP = COP;
        this.CRC = CRC;
        this.CUP = CUP;
        this.CZK = CZK;
        this.DJF = DJF;
        this.DKK = DKK;
        this.DOP = DOP;
        this.DZD = DZD;
        this.EGP = EGP;
        this.ERN = ERN;
        this.ETB = ETB;
        this.EUR = EUR;
        this.FJD = FJD;
        this.FKP = FKP;
        this.FOK = FOK;
        this.GBP = GBP;
        this.GEL = GEL;
        this.GGP = GGP;
        this.GHS = GHS;
        this.GIP = GIP;
        this.GMD = GMD;
        this.GNF = GNF;
        this.GTQ = GTQ;
        this.GYD = GYD;
        this.HKD = HKD;
        this.HNL = HNL;
        this.HRK = HRK;
        this.HTG = HTG;
        this.HUF = HUF;
        this.IDR = IDR;
        this.ILS = ILS;
        this.IMP = IMP;
        this.INR = INR;
        this.IQD = IQD;
        this.IRR = IRR;
        this.ISK = ISK;
        this.JEP = JEP;
        this.JMD = JMD;
        this.JOD = JOD;
        this.JPY = JPY;
        this.KES = KES;
        this.KGS = KGS;
        this.KHR = KHR;
        this.KID = KID;
        this.KMF = KMF;
        this.KRW = KRW;
        this.KWD = KWD;
        this.KYD = KYD;
        this.KZT = KZT;
        this.LAK = LAK;
        this.LBP = LBP;
        this.LKR = LKR;
        this.LRD = LRD;
        this.LSL = LSL;
        this.LYD = LYD;
        this.MAD = MAD;
        this.MDL = MDL;
        this.MGA = MGA;
        this.MKD = MKD;
        this.MMK = MMK;
        this.MNT = MNT;
        this.MOP = MOP;
        this.MRU = MRU;
        this.MUR = MUR;
        this.MVR = MVR;
        this.MWK = MWK;
        this.MXN = MXN;
        this.MYR = MYR;
        this.MZN = MZN;
        this.NAD = NAD;
        this.NGN = NGN;
        this.NIO = NIO;
        this.NOK = NOK;
        this.NPR = NPR;
        this.NZD = NZD;
        this.OMR = OMR;
        this.PAB = PAB;
        this.PGK = PGK;
        this.PHP = PHP;
        this.PKR = PKR;
        this.PLN = PLN;
        this.PYG = PYG;
        this.QAR = QAR;
        this.RON = RON;
        this.RSD = RSD;
        this.RUB = RUB;
        this.RWF = RWF;
        this.SAR = SAR;
        this.SBD = SBD;
        this.SCR = SCR;
        this.SDG = SDG;
        this.SEK = SEK;
        this.SGD = SGD;
        this.SHP = SHP;
        this.SLE = SLE;
        this.SLL = SLL;
        this.SOS = SOS;
        this.SRD = SRD;
        this.SSP = SSP;
        this.STN = STN;
        this.SYP = SYP;
        this.SZL = SZL;
        this.THB = THB;
        this.TJS = TJS;
        this.TMT = TMT;
        this.TND = TND;
        this.TOP = TOP;
        this.TRY = TRY;
        this.TTD = TTD;
        this.TVD = TVD;
        this.TWD = TWD;
        this.TZS = TZS;
        this.UAH = UAH;
        this.UGX = UGX;
        this.UYU = UYU;
        this.UZS = UZS;
        this.VES = VES;
        this.VND = VND;
        this.VUV = VUV;
        this.WST = WST;
        this.XAF = XAF;
        this.XCD = XCD;
        this.XCG = XCG;
        this.XDR = XDR;
        this.XOF = XOF;
        this.XPF = XPF;
        this.YER = YER;
        this.ZAR = ZAR;
        this.ZMW = ZMW;
        this.ZWL = ZWL;
    }

    public float getUSD() {
        return USD;
    }

    public void setUSD(float USD) {
        this.USD = USD;
    }

    public float getAED() {
        return AED;
    }

    public void setAED(float AED) {
        this.AED = AED;
    }

    public float getAFN() {
        return AFN;
    }

    public void setAFN(float AFN) {
        this.AFN = AFN;
    }

    public float getALL() {
        return ALL;
    }

    public void setALL(float ALL) {
        this.ALL = ALL;
    }

    public float getAMD() {
        return AMD;
    }

    public void setAMD(float AMD) {
        this.AMD = AMD;
    }

    public float getANG() {
        return ANG;
    }

    public void setANG(float ANG) {
        this.ANG = ANG;
    }

    public float getAOA() {
        return AOA;
    }

    public void setAOA(float AOA) {
        this.AOA = AOA;
    }

    public float getARS() {
        return ARS;
    }

    public void setARS(float ARS) {
        this.ARS = ARS;
    }

    public float getAUD() {
        return AUD;
    }

    public void setAUD(float AUD) {
        this.AUD = AUD;
    }

    public float getAWG() {
        return AWG;
    }

    public void setAWG(float AWG) {
        this.AWG = AWG;
    }

    public float getAZN() {
        return AZN;
    }

    public void setAZN(float AZN) {
        this.AZN = AZN;
    }

    public float getBAM() {
        return BAM;
    }

    public void setBAM(float BAM) {
        this.BAM = BAM;
    }

    public float getBBD() {
        return BBD;
    }

    public void setBBD(float BBD) {
        this.BBD = BBD;
    }

    public float getBGN() {
        return BGN;
    }

    public void setBGN(float BGN) {
        this.BGN = BGN;
    }

    public float getBHD() {
        return BHD;
    }

    public void setBHD(float BHD) {
        this.BHD = BHD;
    }

    public float getBIF() {
        return BIF;
    }

    public void setBIF(float BIF) {
        this.BIF = BIF;
    }

    public float getBMD() {
        return BMD;
    }

    public void setBMD(float BMD) {
        this.BMD = BMD;
    }

    public float getBOB() {
        return BOB;
    }

    public void setBOB(float BOB) {
        this.BOB = BOB;
    }

    public float getBRL() {
        return BRL;
    }

    public void setBRL(float BRL) {
        this.BRL = BRL;
    }

    public float getBSD() {
        return BSD;
    }

    public void setBSD(float BSD) {
        this.BSD = BSD;
    }

    public float getBWP() {
        return BWP;
    }

    public void setBWP(float BWP) {
        this.BWP = BWP;
    }

    public float getBYN() {
        return BYN;
    }

    public void setBYN(float BYN) {
        this.BYN = BYN;
    }

    public float getBZD() {
        return BZD;
    }

    public void setBZD(float BZD) {
        this.BZD = BZD;
    }

    public float getCDF() {
        return CDF;
    }

    public void setCDF(float CDF) {
        this.CDF = CDF;
    }

    public float getCHF() {
        return CHF;
    }

    public void setCHF(float CHF) {
        this.CHF = CHF;
    }

    public float getCLP() {
        return CLP;
    }

    public void setCLP(float CLP) {
        this.CLP = CLP;
    }

    public float getCNY() {
        return CNY;
    }

    public void setCNY(float CNY) {
        this.CNY = CNY;
    }

    public float getCOP() {
        return COP;
    }

    public void setCOP(float COP) {
        this.COP = COP;
    }

    public float getCRC() {
        return CRC;
    }

    public void setCRC(float CRC) {
        this.CRC = CRC;
    }

    public float getCUP() {
        return CUP;
    }

    public void setCUP(float CUP) {
        this.CUP = CUP;
    }

    public float getCZK() {
        return CZK;
    }

    public void setCZK(float CZK) {
        this.CZK = CZK;
    }

    public float getDJF() {
        return DJF;
    }

    public void setDJF(float DJF) {
        this.DJF = DJF;
    }

    public float getDKK() {
        return DKK;
    }

    public void setDKK(float DKK) {
        this.DKK = DKK;
    }

    public float getDOP() {
        return DOP;
    }

    public void setDOP(float DOP) {
        this.DOP = DOP;
    }

    public float getDZD() {
        return DZD;
    }

    public void setDZD(float DZD) {
        this.DZD = DZD;
    }

    public float getEGP() {
        return EGP;
    }

    public void setEGP(float EGP) {
        this.EGP = EGP;
    }

    public float getERN() {
        return ERN;
    }

    public void setERN(float ERN) {
        this.ERN = ERN;
    }

    public float getETB() {
        return ETB;
    }

    public void setETB(float ETB) {
        this.ETB = ETB;
    }

    public float getEUR() {
        return EUR;
    }

    public void setEUR(float EUR) {
        this.EUR = EUR;
    }

    public float getFJD() {
        return FJD;
    }

    public void setFJD(float FJD) {
        this.FJD = FJD;
    }

    public float getFKP() {
        return FKP;
    }

    public void setFKP(float FKP) {
        this.FKP = FKP;
    }

    public float getFOK() {
        return FOK;
    }

    public void setFOK(float FOK) {
        this.FOK = FOK;
    }

    public float getGBP() {
        return GBP;
    }

    public void setGBP(float GBP) {
        this.GBP = GBP;
    }

    public float getGEL() {
        return GEL;
    }

    public void setGEL(float GEL) {
        this.GEL = GEL;
    }

    public float getGGP() {
        return GGP;
    }

    public void setGGP(float GGP) {
        this.GGP = GGP;
    }

    public float getGHS() {
        return GHS;
    }

    public void setGHS(float GHS) {
        this.GHS = GHS;
    }

    public float getGIP() {
        return GIP;
    }

    public void setGIP(float GIP) {
        this.GIP = GIP;
    }

    public float getGMD() {
        return GMD;
    }

    public void setGMD(float GMD) {
        this.GMD = GMD;
    }

    public float getGNF() {
        return GNF;
    }

    public void setGNF(float GNF) {
        this.GNF = GNF;
    }

    public float getGTQ() {
        return GTQ;
    }

    public void setGTQ(float GTQ) {
        this.GTQ = GTQ;
    }

    public float getGYD() {
        return GYD;
    }

    public void setGYD(float GYD) {
        this.GYD = GYD;
    }

    public float getHKD() {
        return HKD;
    }

    public void setHKD(float HKD) {
        this.HKD = HKD;
    }

    public float getHNL() {
        return HNL;
    }

    public void setHNL(float HNL) {
        this.HNL = HNL;
    }

    public float getHRK() {
        return HRK;
    }

    public void setHRK(float HRK) {
        this.HRK = HRK;
    }

    public float getHTG() {
        return HTG;
    }

    public void setHTG(float HTG) {
        this.HTG = HTG;
    }

    public float getHUF() {
        return HUF;
    }

    public void setHUF(float HUF) {
        this.HUF = HUF;
    }

    public float getIDR() {
        return IDR;
    }

    public void setIDR(float IDR) {
        this.IDR = IDR;
    }

    public float getILS() {
        return ILS;
    }

    public void setILS(float ILS) {
        this.ILS = ILS;
    }

    public float getIMP() {
        return IMP;
    }

    public void setIMP(float IMP) {
        this.IMP = IMP;
    }

    public float getINR() {
        return INR;
    }

    public void setINR(float INR) {
        this.INR = INR;
    }

    public float getIQD() {
        return IQD;
    }

    public void setIQD(float IQD) {
        this.IQD = IQD;
    }

    public float getIRR() {
        return IRR;
    }

    public void setIRR(float IRR) {
        this.IRR = IRR;
    }

    public float getISK() {
        return ISK;
    }

    public void setISK(float ISK) {
        this.ISK = ISK;
    }

    public float getJEP() {
        return JEP;
    }

    public void setJEP(float JEP) {
        this.JEP = JEP;
    }

    public float getJMD() {
        return JMD;
    }

    public void setJMD(float JMD) {
        this.JMD = JMD;
    }

    public float getJOD() {
        return JOD;
    }

    public void setJOD(float JOD) {
        this.JOD = JOD;
    }

    public float getJPY() {
        return JPY;
    }

    public void setJPY(float JPY) {
        this.JPY = JPY;
    }

    public float getKES() {
        return KES;
    }

    public void setKES(float KES) {
        this.KES = KES;
    }

    public float getKGS() {
        return KGS;
    }

    public void setKGS(float KGS) {
        this.KGS = KGS;
    }

    public float getKHR() {
        return KHR;
    }

    public void setKHR(float KHR) {
        this.KHR = KHR;
    }

    public float getKID() {
        return KID;
    }

    public void setKID(float KID) {
        this.KID = KID;
    }

    public float getKMF() {
        return KMF;
    }

    public void setKMF(float KMF) {
        this.KMF = KMF;
    }

    public float getKRW() {
        return KRW;
    }

    public void setKRW(float KRW) {
        this.KRW = KRW;
    }

    public float getKWD() {
        return KWD;
    }

    public void setKWD(float KWD) {
        this.KWD = KWD;
    }

    public float getKYD() {
        return KYD;
    }

    public void setKYD(float KYD) {
        this.KYD = KYD;
    }

    public float getKZT() {
        return KZT;
    }

    public void setKZT(float KZT) {
        this.KZT = KZT;
    }

    public float getLAK() {
        return LAK;
    }

    public void setLAK(float LAK) {
        this.LAK = LAK;
    }

    public float getLBP() {
        return LBP;
    }

    public void setLBP(float LBP) {
        this.LBP = LBP;
    }

    public float getLKR() {
        return LKR;
    }

    public void setLKR(float LKR) {
        this.LKR = LKR;
    }

    public float getLRD() {
        return LRD;
    }

    public void setLRD(float LRD) {
        this.LRD = LRD;
    }

    public float getLSL() {
        return LSL;
    }

    public void setLSL(float LSL) {
        this.LSL = LSL;
    }

    public float getLYD() {
        return LYD;
    }

    public void setLYD(float LYD) {
        this.LYD = LYD;
    }

    public float getMAD() {
        return MAD;
    }

    public void setMAD(float MAD) {
        this.MAD = MAD;
    }

    public float getMDL() {
        return MDL;
    }

    public void setMDL(float MDL) {
        this.MDL = MDL;
    }

    public float getMGA() {
        return MGA;
    }

    public void setMGA(float MGA) {
        this.MGA = MGA;
    }

    public float getMKD() {
        return MKD;
    }

    public void setMKD(float MKD) {
        this.MKD = MKD;
    }

    public float getMMK() {
        return MMK;
    }

    public void setMMK(float MMK) {
        this.MMK = MMK;
    }

    public float getMNT() {
        return MNT;
    }

    public void setMNT(float MNT) {
        this.MNT = MNT;
    }

    public float getMOP() {
        return MOP;
    }

    public void setMOP(float MOP) {
        this.MOP = MOP;
    }

    public float getMRU() {
        return MRU;
    }

    public void setMRU(float MRU) {
        this.MRU = MRU;
    }

    public float getMUR() {
        return MUR;
    }

    public void setMUR(float MUR) {
        this.MUR = MUR;
    }

    public float getMVR() {
        return MVR;
    }

    public void setMVR(float MVR) {
        this.MVR = MVR;
    }

    public float getMWK() {
        return MWK;
    }

    public void setMWK(float MWK) {
        this.MWK = MWK;
    }

    public float getMXN() {
        return MXN;
    }

    public void setMXN(float MXN) {
        this.MXN = MXN;
    }

    public float getMYR() {
        return MYR;
    }

    public void setMYR(float MYR) {
        this.MYR = MYR;
    }

    public float getMZN() {
        return MZN;
    }

    public void setMZN(float MZN) {
        this.MZN = MZN;
    }

    public float getNAD() {
        return NAD;
    }

    public void setNAD(float NAD) {
        this.NAD = NAD;
    }

    public float getNGN() {
        return NGN;
    }

    public void setNGN(float NGN) {
        this.NGN = NGN;
    }

    public float getNIO() {
        return NIO;
    }

    public void setNIO(float NIO) {
        this.NIO = NIO;
    }

    public float getNOK() {
        return NOK;
    }

    public void setNOK(float NOK) {
        this.NOK = NOK;
    }

    public float getNPR() {
        return NPR;
    }

    public void setNPR(float NPR) {
        this.NPR = NPR;
    }

    public float getNZD() {
        return NZD;
    }

    public void setNZD(float NZD) {
        this.NZD = NZD;
    }

    public float getOMR() {
        return OMR;
    }

    public void setOMR(float OMR) {
        this.OMR = OMR;
    }

    public float getPAB() {
        return PAB;
    }

    public void setPAB(float PAB) {
        this.PAB = PAB;
    }

    public float getPGK() {
        return PGK;
    }

    public void setPGK(float PGK) {
        this.PGK = PGK;
    }

    public float getPHP() {
        return PHP;
    }

    public void setPHP(float PHP) {
        this.PHP = PHP;
    }

    public float getPKR() {
        return PKR;
    }

    public void setPKR(float PKR) {
        this.PKR = PKR;
    }

    public float getPLN() {
        return PLN;
    }

    public void setPLN(float PLN) {
        this.PLN = PLN;
    }

    public float getPYG() {
        return PYG;
    }

    public void setPYG(float PYG) {
        this.PYG = PYG;
    }

    public float getQAR() {
        return QAR;
    }

    public void setQAR(float QAR) {
        this.QAR = QAR;
    }

    public float getRON() {
        return RON;
    }

    public void setRON(float RON) {
        this.RON = RON;
    }

    public float getRSD() {
        return RSD;
    }

    public void setRSD(float RSD) {
        this.RSD = RSD;
    }

    public float getRUB() {
        return RUB;
    }

    public void setRUB(float RUB) {
        this.RUB = RUB;
    }

    public float getRWF() {
        return RWF;
    }

    public void setRWF(float RWF) {
        this.RWF = RWF;
    }

    public float getSAR() {
        return SAR;
    }

    public void setSAR(float SAR) {
        this.SAR = SAR;
    }

    public float getSBD() {
        return SBD;
    }

    public void setSBD(float SBD) {
        this.SBD = SBD;
    }

    public float getSCR() {
        return SCR;
    }

    public void setSCR(float SCR) {
        this.SCR = SCR;
    }

    public float getSDG() {
        return SDG;
    }

    public void setSDG(float SDG) {
        this.SDG = SDG;
    }

    public float getSEK() {
        return SEK;
    }

    public void setSEK(float SEK) {
        this.SEK = SEK;
    }

    public float getSGD() {
        return SGD;
    }

    public void setSGD(float SGD) {
        this.SGD = SGD;
    }

    public float getSHP() {
        return SHP;
    }

    public void setSHP(float SHP) {
        this.SHP = SHP;
    }

    public float getSLE() {
        return SLE;
    }

    public void setSLE(float SLE) {
        this.SLE = SLE;
    }

    public float getSLL() {
        return SLL;
    }

    public void setSLL(float SLL) {
        this.SLL = SLL;
    }

    public float getSOS() {
        return SOS;
    }

    public void setSOS(float SOS) {
        this.SOS = SOS;
    }

    public float getSRD() {
        return SRD;
    }

    public void setSRD(float SRD) {
        this.SRD = SRD;
    }

    public float getSSP() {
        return SSP;
    }

    public void setSSP(float SSP) {
        this.SSP = SSP;
    }

    public float getSTN() {
        return STN;
    }

    public void setSTN(float STN) {
        this.STN = STN;
    }

    public float getSYP() {
        return SYP;
    }

    public void setSYP(float SYP) {
        this.SYP = SYP;
    }

    public float getSZL() {
        return SZL;
    }

    public void setSZL(float SZL) {
        this.SZL = SZL;
    }

    public float getTHB() {
        return THB;
    }

    public void setTHB(float THB) {
        this.THB = THB;
    }

    public float getTJS() {
        return TJS;
    }

    public void setTJS(float TJS) {
        this.TJS = TJS;
    }

    public float getTMT() {
        return TMT;
    }

    public void setTMT(float TMT) {
        this.TMT = TMT;
    }

    public float getTND() {
        return TND;
    }

    public void setTND(float TND) {
        this.TND = TND;
    }

    public float getTOP() {
        return TOP;
    }

    public void setTOP(float TOP) {
        this.TOP = TOP;
    }

    public float getTRY() {
        return TRY;
    }

    public void setTRY(float TRY) {
        this.TRY = TRY;
    }

    public float getTTD() {
        return TTD;
    }

    public void setTTD(float TTD) {
        this.TTD = TTD;
    }

    public float getTVD() {
        return TVD;
    }

    public void setTVD(float TVD) {
        this.TVD = TVD;
    }

    public float getTWD() {
        return TWD;
    }

    public void setTWD(float TWD) {
        this.TWD = TWD;
    }

    public float getTZS() {
        return TZS;
    }

    public void setTZS(float TZS) {
        this.TZS = TZS;
    }

    public float getUAH() {
        return UAH;
    }

    public void setUAH(float UAH) {
        this.UAH = UAH;
    }

    public float getUGX() {
        return UGX;
    }

    public void setUGX(float UGX) {
        this.UGX = UGX;
    }

    public float getUYU() {
        return UYU;
    }

    public void setUYU(float UYU) {
        this.UYU = UYU;
    }

    public float getUZS() {
        return UZS;
    }

    public void setUZS(float UZS) {
        this.UZS = UZS;
    }

    public float getVES() {
        return VES;
    }

    public void setVES(float VES) {
        this.VES = VES;
    }

    public float getVND() {
        return VND;
    }

    public void setVND(float VND) {
        this.VND = VND;
    }

    public float getVUV() {
        return VUV;
    }

    public void setVUV(float VUV) {
        this.VUV = VUV;
    }

    public float getWST() {
        return WST;
    }

    public void setWST(float WST) {
        this.WST = WST;
    }

    public float getXAF() {
        return XAF;
    }

    public void setXAF(float XAF) {
        this.XAF = XAF;
    }

    public float getXCD() {
        return XCD;
    }

    public void setXCD(float XCD) {
        this.XCD = XCD;
    }

    public float getXCG() {
        return XCG;
    }

    public void setXCG(float XCG) {
        this.XCG = XCG;
    }

    public float getXDR() {
        return XDR;
    }

    public void setXDR(float XDR) {
        this.XDR = XDR;
    }

    public float getXOF() {
        return XOF;
    }

    public void setXOF(float XOF) {
        this.XOF = XOF;
    }

    public float getXPF() {
        return XPF;
    }

    public void setXPF(float XPF) {
        this.XPF = XPF;
    }

    public float getYER() {
        return YER;
    }

    public void setYER(float YER) {
        this.YER = YER;
    }

    public float getZAR() {
        return ZAR;
    }

    public void setZAR(float ZAR) {
        this.ZAR = ZAR;
    }

    public float getZMW() {
        return ZMW;
    }

    public void setZMW(float ZMW) {
        this.ZMW = ZMW;
    }

    public float getZWL() {
        return ZWL;
    }

    public void setZWL(float ZWL) {
        this.ZWL = ZWL;
    }
}

package com.quanlybandienthoai.entity;

import java.io.Serializable;

public class NhaSX implements Serializable {
    private static final long serialVersionUID = -4851527215154929000L;

    protected String maNSX;
    protected String tenNSX;
    protected String sdtNSX;
    protected String diachiNSX;
    protected String emailNSX;

    public NhaSX() {
        this.maNSX = null;
        this.tenNSX = null;
        this.sdtNSX = null;
        this.diachiNSX = null;
        this.emailNSX = null;
    }

    public NhaSX(String maNSX, String tenNSX, String sdtNSX, String diachiNSX, String emailNSX) {
        this.maNSX = maNSX;
        this.tenNSX = tenNSX;
        this.sdtNSX = sdtNSX;
        this.diachiNSX = diachiNSX;
        this.emailNSX = emailNSX;
    }

    public String getMaNSX() {
        return maNSX;
    }

    public void setMaNSX(String maNSX) {
        this.maNSX = maNSX;
    }

    public String getTenNSX() {
        return tenNSX;
    }

    public void setTenNSX(String tenNSX) {
        this.tenNSX = tenNSX;
    }

    public String getSdtNSX() {
        return sdtNSX;
    }

    public void setSdtNSX(String sdtNSX) {
        this.sdtNSX = sdtNSX;
    }

    public String getDiachiNSX() {
        return diachiNSX;
    }

    public void setDiachiNSX(String diachiNSX) {
        this.diachiNSX = diachiNSX;
    }

    public String getEmailNSX() {
        return emailNSX;
    }

    public void setEmailNSX(String emailNSX) {
        this.emailNSX = emailNSX;
    }
}

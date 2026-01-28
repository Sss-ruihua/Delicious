package com.domain;

public class Productshow {
    private int cid;
    private String product_name;
    private int product_value;
    private String kind;
    private int number;
    private int userid;

    public int getCid() {
        return cid;
    }

    public void setCid(int cid) {
        this.cid = cid;
    }

    public String getProduct_name() {
        return product_name;
    }

    public void setProduct_name(String product_name) {
        this.product_name = product_name;
    }

    public int getProduct_value() {
        return product_value;
    }

    public void setProduct_value(int product_value) {
        this.product_value = product_value;
    }

    public String getKind() {
        return kind;
    }

    public void setKind(String kind) {
        this.kind = kind;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public int getUserid() {
        return userid;
    }

    public void setUserid(int userid) {
        this.userid = userid;
    }

    public Productshow(int cid, String product_name, int product_value, String kind, int number, int userid) {
        this.cid = cid;
        this.product_name = product_name;
        this.product_value = product_value;
        this.kind = kind;
        this.number = number;
        this.userid = userid;
    }

    public Productshow() {
    }
}

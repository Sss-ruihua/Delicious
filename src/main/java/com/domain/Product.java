package com.domain;

public class Product {
    private int pid;
    private String product_name;
    private int product_value;
    private String  description;
    private String main_img;
    private String minor_img;
    private String text;

    public int getPid() {
        return pid;
    }

    public void setPid(int pid) {
        this.pid = pid;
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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getMain_img() {
        return main_img;
    }

    public void setMain_img(String main_img) {
        this.main_img = main_img;
    }

    public String getMinor_img() {
        return minor_img;
    }

    public void setMinor_img(String minor_img) {
        this.minor_img = minor_img;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public Product(int pid, String product_name, int product_value, String description, String main_img, String minor_img, String text) {
        this.pid = pid;
        this.product_name = product_name;
        this.product_value = product_value;
        this.description = description;
        this.main_img = main_img;
        this.minor_img = minor_img;
        this.text = text;
    }

    public Product() {
    }
}

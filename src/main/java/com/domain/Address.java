package com.domain;

public class Address {
    private int aid;
    private String name;
    private String phone_number;
    private String address;
    private String postal_code;
    private int add_user;
    private String more_address;
    private String default_address;

    public int getAid() {
        return aid;
    }

    public void setAid(int aid) {
        this.aid = aid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone_number() {
        return phone_number;
    }

    public void setPhone_number(String phone_number) {
        this.phone_number = phone_number;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPostal_code() {
        return postal_code;
    }

    public void setPostal_code(String postal_code) {
        this.postal_code = postal_code;
    }

    public int getAdd_user() {
        return add_user;
    }

    public void setAdd_user(int add_user) {
        this.add_user = add_user;
    }

    public String getMore_address() {
        return more_address;
    }

    public void setMore_address(String more_address) {
        this.more_address = more_address;
    }

    public String getDefault_address() {
        return default_address;
    }

    public void setDefault_address(String default_address) {
        this.default_address = default_address;
    }

    public Address(int aid, String name, String phone_number, String address, String postal_code, int add_user, String more_address, String default_address) {
        this.aid = aid;
        this.name = name;
        this.phone_number = phone_number;
        this.address = address;
        this.postal_code = postal_code;
        this.add_user = add_user;
        this.more_address = more_address;
        this.default_address = default_address;
    }

    public Address() {
    }
}

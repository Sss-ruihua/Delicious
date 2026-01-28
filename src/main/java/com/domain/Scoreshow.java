package com.domain;

public class Scoreshow {
    private int mid;//评论id
    private String content;//评论内容
    private int product_id;//被评商品id
    private int user_id;//评论者id
    private int parent_comment_id;//父评论的id，如果为主评论，该属性应为0

    private int score;//评分1-5

    private String main_time ;//写评论的时间

    private String username;//评论者名称

    private String imagepath;//评论者头像路径

    public int getMid() {
        return mid;
    }

    public void setMid(int mid) {
        this.mid = mid;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public int getProduct_id() {
        return product_id;
    }

    public void setProduct_id(int product_id) {
        this.product_id = product_id;
    }

    public int getUser_id() {
        return user_id;
    }

    public void setUser_id(int user_id) {
        this.user_id = user_id;
    }

    public int getParent_comment_id() {
        return parent_comment_id;
    }

    public void setParent_comment_id(int parent_comment_id) {
        this.parent_comment_id = parent_comment_id;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public String getMain_time() {
        return main_time;
    }

    public void setMain_time(String main_time) {
        this.main_time = main_time;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getImagepath() {
        return imagepath;
    }

    public void setImagepath(String imagepath) {
        this.imagepath = imagepath;
    }

    public Scoreshow(int mid, String content, int product_id, int user_id, int parent_comment_id, int score, String main_time, String username, String imagepath) {
        this.mid = mid;
        this.content = content;
        this.product_id = product_id;
        this.user_id = user_id;
        this.parent_comment_id = parent_comment_id;
        this.score = score;
        this.main_time = main_time;
        this.username = username;
        this.imagepath = imagepath;
    }

    public Scoreshow() {
    }
}

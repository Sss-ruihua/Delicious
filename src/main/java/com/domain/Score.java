package com.domain;

import java.sql.Timestamp;

public class Score {
    private int mid;//评论id
    private String content;//评论内容
    private int product_id;//被评商品id
    private int userid;//评论者id
    private int parent_comment_id;//父评论的id，如果为主评论，该属性应为0

    private int score;//评分1-5

    private String main_time ;//写评论的时间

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

    public int getUserid() {
        return userid;
    }

    public void setUserid(int userid) {
        this.userid = userid;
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

    public Score(int mid, String content, int product_id, int userid, int parent_comment_id, int score, String main_time) {
        this.mid = mid;
        this.content = content;
        this.product_id = product_id;
        this.userid = userid;
        this.parent_comment_id = parent_comment_id;
        this.score = score;
        this.main_time = main_time;
    }

    @Override
    public String toString() {
        return "Score{" +
                "mid=" + mid +
                ", content='" + content + '\'' +
                ", product_id=" + product_id +
                ", userid=" + userid +
                ", parent_comment_id=" + parent_comment_id +
                ", score=" + score +
                ", main_time='" + main_time + '\'' +
                '}';
    }

    public Score() {
    }
}

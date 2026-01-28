package com.domain;

import java.util.List;

public class PageBean {
    private int totalCount;//总记录数（查）
    private int totalPage;//总页数（算）
    private int currentPage;//当前页码（前台提交）
    private int pageSize;//每页显示的条数（前台提交）
    private List list ;//每页显示的数据集合（查）

    public int getTotalCount() {
        return totalCount;
    }

    public void setTotalCount(int totalCount) {
        this.totalCount = totalCount;
    }

    public int getTotalPage() {
        return totalPage;
    }

    public void setTotalPage(int totalPage) {
        this.totalPage = totalPage;
    }

    public int getCurrentPage() {
        return currentPage;
    }

    public void setCurrentPage(int currentPage) {
        this.currentPage = currentPage;
    }

    public int getPageSize() {
        return pageSize;
    }

    public void setPageSize(int pageSize) {
        this.pageSize = pageSize;
    }

    public List getList() {
        return list;
    }

    public void setList(List list) {
        this.list = list;
    }

    public PageBean(int totalCount, int totalPage, int currentPage, int pageSize, List list) {
        this.totalCount = totalCount;
        this.totalPage = totalPage;
        this.currentPage = currentPage;
        this.pageSize = pageSize;
        this.list = list;
    }

    public PageBean() {
    }


}

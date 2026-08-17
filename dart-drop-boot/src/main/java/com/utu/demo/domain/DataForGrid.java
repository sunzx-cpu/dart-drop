package com.utu.demo.domain;

import java.util.List;

/**
 * 后台管理中表格返回的数据
 */
public class DataForGrid {
    private int total;
    private List rows;

    public DataForGrid() {
    }

    public DataForGrid(int total, List data) {
        this.total = total;
        this.rows = data;
    }

    public int getTotal() {
        return total;
    }

    public void setTotal(int total) {
        this.total = total;
    }

    public List getData() {
        return rows;
    }

    public void setData(List data) {
        this.rows = data;
    }

    @Override
    public String toString() {
        return "DataForGrid{" +
                "total=" + total +
                ", rows=" + rows +
                '}';
    }
}

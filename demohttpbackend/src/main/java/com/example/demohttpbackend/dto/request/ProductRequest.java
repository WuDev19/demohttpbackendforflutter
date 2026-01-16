package com.example.demohttpbackend.dto.request;

public class ProductRequest {
    private String tenNguoiBan;
    private Integer giaSp;
    private String motaSp;
    private String thumbnail;
    private Integer giamgia;

    public ProductRequest() {
    }

    public ProductRequest(String tenNguoiBan, Integer giaSp, String motaSp, String thumbnail, Integer giamgia) {
        this.tenNguoiBan = tenNguoiBan;
        this.giaSp = giaSp;
        this.motaSp = motaSp;
        this.thumbnail = thumbnail;
        this.giamgia = giamgia;
    }

    public String getTenNguoiBan() {
        return tenNguoiBan;
    }

    public void setTenNguoiBan(String tenNguoiBan) {
        this.tenNguoiBan = tenNguoiBan;
    }

    public Integer getGiaSp() {
        return giaSp;
    }

    public void setGiaSp(Integer giaSp) {
        this.giaSp = giaSp;
    }

    public String getMotaSp() {
        return motaSp;
    }

    public void setMotaSp(String motaSp) {
        this.motaSp = motaSp;
    }

    public String getThumbnail() {
        return thumbnail;
    }

    public void setThumbnail(String thumbnail) {
        this.thumbnail = thumbnail;
    }

    public Integer getGiamgia() {
        return giamgia;
    }

    public void setGiamgia(Integer giamgia) {
        this.giamgia = giamgia;
    }

}

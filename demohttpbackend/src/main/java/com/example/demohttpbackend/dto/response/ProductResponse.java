package com.example.demohttpbackend.dto.response;

public class ProductResponse {
    private Integer maSp;
    private String tenNguoiBan;
    private Integer giaSp;
    private String motaSp;
    private String thumbnail;
    private Integer giamgia;
    private Integer numberBought;

    public ProductResponse() {
    }

    public ProductResponse(Integer maSp, String tenNguoiBan, Integer giaSp, String motaSp, String thumbnail, Integer giamgia, Integer numberBought) {
        this.maSp = maSp;
        this.tenNguoiBan = tenNguoiBan;
        this.giaSp = giaSp;
        this.motaSp = motaSp;
        this.thumbnail = thumbnail;
        this.giamgia = giamgia;
        this.numberBought = numberBought;
    }

    public Integer getMaSp() {
        return maSp;
    }

    public void setMaSp(Integer maSp) {
        this.maSp = maSp;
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

    public Integer getNumberBought() {
        return numberBought;
    }

    public void setNumberBought(Integer numberBought) {
        this.numberBought = numberBought;
    }

    @Override
    public String toString() {
        return "ProductResponse{" +
                "maSp=" + maSp +
                ", tenNguoiBan='" + tenNguoiBan + '\'' +
                ", giaSp=" + giaSp +
                ", motaSp='" + motaSp + '\'' +
                ", thumbnail='" + thumbnail + '\'' +
                ", giamgia=" + giamgia +
                ", numberBought=" + numberBought +
                '}';
    }
}

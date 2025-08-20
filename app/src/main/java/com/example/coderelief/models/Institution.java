package com.example.coderelief.models;

import java.util.Date;

/**
 * 요양원 정보 모델 클래스
 * DB 스키마 institution 테이블과 매핑
 */
public class Institution {
    private Long institutionId;
    private String name;
    private String address;
    private String phone;
    private String description;
    private Double latitude;
    private Double longitude;
    private Date createdAt;
    private Date updatedAt;

    // 기본 생성자
    public Institution() {}

    // 전체 필드 생성자
    public Institution(Long institutionId, String name, String address, String phone,
                      String description, Double latitude, Double longitude,
                      Date createdAt, Date updatedAt) {
        this.institutionId = institutionId;
        this.name = name;
        this.address = address;
        this.phone = phone;
        this.description = description;
        this.latitude = latitude;
        this.longitude = longitude;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    // 간편 생성자 (UI 표시용)
    public Institution(Long institutionId, String name, String address, String phone) {
        this.institutionId = institutionId;
        this.name = name;
        this.address = address;
        this.phone = phone;
    }

    // Getters and Setters
    public Long getInstitutionId() {
        return institutionId;
    }

    public void setInstitutionId(Long institutionId) {
        this.institutionId = institutionId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Double getLatitude() {
        return latitude;
    }

    public void setLatitude(Double latitude) {
        this.latitude = latitude;
    }

    public Double getLongitude() {
        return longitude;
    }

    public void setLongitude(Double longitude) {
        this.longitude = longitude;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    public Date getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Date updatedAt) {
        this.updatedAt = updatedAt;
    }

    @Override
    public String toString() {
        return "Institution{" +
                "institutionId=" + institutionId +
                ", name='" + name + '\'' +
                ", address='" + address + '\'' +
                ", phone='" + phone + '\'' +
                '}';
    }
}
package com.example.coderelief.models;

/**
 * 요양원 검색 결과 모델 클래스
 * DB 스키마 institution 테이블과 매핑 (검색 결과 표시용)
 */
public class CareCenter {
    private Long institutionId;
    private String name;
    private String address;
    private String phone;
    private String description;
    private Double distanceKm; // 사용자 위치로부터의 거리

    // 기본 생성자
    public CareCenter() {}

    // 간편 생성자 (UI 표시용)
    public CareCenter(Long institutionId, String name, String address, String phone, Double distanceKm) {
        this.institutionId = institutionId;
        this.name = name;
        this.address = address;
        this.phone = phone;
        this.distanceKm = distanceKm;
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

    public Double getDistanceKm() {
        return distanceKm;
    }

    public void setDistanceKm(Double distanceKm) {
        this.distanceKm = distanceKm;
    }

    /**
     * 거리 표시용 포맷팅
     */
    public String getFormattedDistance() {
        if (distanceKm == null) return "거리 정보 없음";
        if (distanceKm < 1.0) {
            return String.format("%.0fm", distanceKm * 1000);
        } else {
            return String.format("%.1fkm", distanceKm);
        }
    }

    @Override
    public String toString() {
        return "CareCenter{" +
                "institutionId=" + institutionId +
                ", name='" + name + '\'' +
                ", address='" + address + '\'' +
                ", distanceKm=" + distanceKm +
                '}';
    }
}
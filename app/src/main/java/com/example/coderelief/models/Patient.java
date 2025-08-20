package com.example.coderelief.models;

import java.util.Date;

/**
 * 환자 정보 모델 클래스
 * DB 스키마 patient 테이블과 매핑
 */
public class Patient {
    private Long patientId;
    private Long institutionId;
    private Long guardianId;
    private String name;
    private Integer age;
    private String roomNumber;
    private String careLevel;
    private Date admissionDate;
    private Date createdAt;
    private Date updatedAt;

    // 기본 생성자
    public Patient() {}

    // 전체 필드 생성자
    public Patient(Long patientId, Long institutionId, Long guardianId, String name, 
                   Integer age, String roomNumber, String careLevel, Date admissionDate,
                   Date createdAt, Date updatedAt) {
        this.patientId = patientId;
        this.institutionId = institutionId;
        this.guardianId = guardianId;
        this.name = name;
        this.age = age;
        this.roomNumber = roomNumber;
        this.careLevel = careLevel;
        this.admissionDate = admissionDate;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    // 간편 생성자 (UI 표시용)
    public Patient(Long patientId, String name, Integer age, String roomNumber, String careLevel) {
        this.patientId = patientId;
        this.name = name;
        this.age = age;
        this.roomNumber = roomNumber;
        this.careLevel = careLevel;
    }

    // Getters and Setters
    public Long getPatientId() {
        return patientId;
    }

    public void setPatientId(Long patientId) {
        this.patientId = patientId;
    }

    public Long getInstitutionId() {
        return institutionId;
    }

    public void setInstitutionId(Long institutionId) {
        this.institutionId = institutionId;
    }

    public Long getGuardianId() {
        return guardianId;
    }

    public void setGuardianId(Long guardianId) {
        this.guardianId = guardianId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(String roomNumber) {
        this.roomNumber = roomNumber;
    }

    public String getCareLevel() {
        return careLevel;
    }

    public void setCareLevel(String careLevel) {
        this.careLevel = careLevel;
    }

    public Date getAdmissionDate() {
        return admissionDate;
    }

    public void setAdmissionDate(Date admissionDate) {
        this.admissionDate = admissionDate;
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
        return "Patient{" +
                "patientId=" + patientId +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", roomNumber='" + roomNumber + '\'' +
                ", careLevel='" + careLevel + '\'' +
                '}';
    }
}
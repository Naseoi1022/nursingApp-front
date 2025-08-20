package com.example.coderelief.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.coderelief.DashboardActivity;
import com.example.coderelief.R;
import com.example.coderelief.adapters.PatientAdapter;
import com.example.coderelief.adapters.FamilyMemberAdapter;
import com.example.coderelief.models.Patient;

import java.util.ArrayList;
import java.util.List;

public class PatientListFragment extends Fragment implements PatientAdapter.OnPatientActionListener, FamilyMemberAdapter.OnFamilyActionListener {
    
    private TextView tvTitle;
    private RecyclerView recyclerViewPatients;
    private PatientAdapter patientAdapter;
    private FamilyMemberAdapter familyMemberAdapter;
    
    private String userRole;
    private List<Patient> patients;
    
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, 
                           @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_patient_list, container, false);
    }
    
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        
        initViews(view);
        getUserRole();
        setupRecyclerView();
        loadSamplePatients();
    }
    
    private void initViews(View view) {
        tvTitle = view.findViewById(R.id.tv_title);
        recyclerViewPatients = view.findViewById(R.id.recycler_view_patients);
    }
    
    private void getUserRole() {
        Bundle args = getArguments();
        if (args != null) {
            userRole = args.getString("user_role", "guardian");
        } else {
            userRole = "guardian";
        }
        
        // Set title based on role
        if ("caregiver".equals(userRole)) {
            tvTitle.setText("수급자 목록");
        } else {
            tvTitle.setText("내 가족 목록");
        }
    }
    
    private void setupRecyclerView() {
        recyclerViewPatients.setLayoutManager(new LinearLayoutManager(getContext()));
        
        if ("caregiver".equals(userRole)) {
            // 직원용 - 기존 PatientAdapter 사용
            patientAdapter = new PatientAdapter(this);
            recyclerViewPatients.setAdapter(patientAdapter);
        } else {
            // 보호자용 - FamilyMemberAdapter 사용
            familyMemberAdapter = new FamilyMemberAdapter(this);
            recyclerViewPatients.setAdapter(familyMemberAdapter);
        }
    }
    
    private void loadSamplePatients() {
        // TODO: 실제 구현에서는 Repository나 API에서 데이터 로드
        patients = new ArrayList<>();
        patients.add(new Patient(1L, "김영희", 80, "101", "3"));
        patients.add(new Patient(2L, "박철수", 85, "102", "2"));
        patients.add(new Patient(3L, "이미영", 78, "103", "4"));
        
        if ("caregiver".equals(userRole)) {
            patientAdapter.updatePatients(patients);
        } else {
            familyMemberAdapter.updateFamilyMembers(patients);
        }
    }
    
    // PatientAdapter.OnPatientActionListener 구현 (직원용)
    @Override
    public void onPatientDetailClick(Patient patient) {
        CaregiverPatientDetailFragment fragment = new CaregiverPatientDetailFragment();
        Bundle args = new Bundle();
        args.putLong("patient_id", patient.getPatientId());
        args.putString("patient_name", patient.getName());
        args.putInt("patient_age", patient.getAge());
        args.putString("room_number", patient.getRoomNumber());
        args.putString("care_level", patient.getCareLevel());
        args.putString("user_role", userRole);
        fragment.setArguments(args);
        
        ((DashboardActivity) requireActivity()).navigateToFragment(fragment);
    }
    
    @Override
    public void onContactGuardianClick(Patient patient) {
        ChatFragment fragment = new ChatFragment();
        Bundle args = new Bundle();
        args.putString("chat_type", "guardian");
        args.putLong("patient_id", patient.getPatientId());
        args.putString("patient_name", patient.getName());
        args.putString("user_role", userRole);
        fragment.setArguments(args);
        ((DashboardActivity) requireActivity()).navigateToFragment(fragment);
    }
    
    // FamilyMemberAdapter.OnFamilyActionListener 구현 (보호자용)
    @Override
    public void onFamilyDetailClick(Patient familyMember) {
        GuardianPatientDetailFragment fragment = new GuardianPatientDetailFragment();
        Bundle args = new Bundle();
        args.putLong("patient_id", familyMember.getPatientId());
        args.putString("patient_name", familyMember.getName());
        args.putInt("patient_age", familyMember.getAge());
        args.putString("room_number", familyMember.getRoomNumber());
        args.putString("care_level", familyMember.getCareLevel());
        args.putString("user_role", userRole);
        // 요양원 이름도 전달 (실제로는 DB에서 조회)
        args.putString("care_center_name", getCareCenterName(familyMember.getName()));
        fragment.setArguments(args);
        
        ((DashboardActivity) requireActivity()).navigateToFragment(fragment);
    }
    
    @Override
    public void onChatWithCenterClick(Patient familyMember) {
        ChatFragment fragment = new ChatFragment();
        Bundle args = new Bundle();
        args.putString("chat_type", "care_center");
        args.putLong("patient_id", familyMember.getPatientId());
        args.putString("patient_name", familyMember.getName());
        args.putString("user_role", userRole);
        args.putString("care_center_name", getCareCenterName(familyMember.getName()));
        fragment.setArguments(args);
        ((DashboardActivity) requireActivity()).navigateToFragment(fragment);
    }
    
    private String getCareCenterName(String familyName) {
        // TODO: 실제로는 Patient 모델에 careCenterName 필드 추가하거나 DB 조인으로 조회
        switch (familyName) {
            case "김영희":
                return "행복한 노인요양원";
            case "박철수":
                return "사랑채 요양원";
            case "이미영":
                return "평안 실버케어";
            default:
                return "요양원";
        }
    }
    
}
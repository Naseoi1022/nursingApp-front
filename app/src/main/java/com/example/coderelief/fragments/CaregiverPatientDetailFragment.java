package com.example.coderelief.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.coderelief.DashboardActivity;
import com.example.coderelief.R;

public class CaregiverPatientDetailFragment extends Fragment {
    
    private TextView tvTitle, tvPatientName, tvPatientInfo;
    private Button btnMealRecord, btnActivityRecord, btnNewsWrite, btnIndividualNotice;
    
    private String patientName;
    private String userRole;
    
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, 
                           @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_caregiver_patient_detail, container, false);
    }
    
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        
        initViews(view);
        getArgumentsData();
        loadPatientInfo();
        setupClickListeners();
    }
    
    private void initViews(View view) {
        tvTitle = view.findViewById(R.id.tv_title);
        tvPatientName = view.findViewById(R.id.tv_patient_name);
        tvPatientInfo = view.findViewById(R.id.tv_patient_info);
        btnMealRecord = view.findViewById(R.id.btn_meal_record);
        btnActivityRecord = view.findViewById(R.id.btn_activity_record);
        btnNewsWrite = view.findViewById(R.id.btn_news_write);
        btnIndividualNotice = view.findViewById(R.id.btn_individual_notice);
    }
    
    private void getArgumentsData() {
        Bundle args = getArguments();
        if (args != null) {
            patientName = args.getString("patient_name", "환자");
            userRole = args.getString("user_role", "caregiver");
        } else {
            patientName = "환자";
            userRole = "caregiver";
        }
    }
    
    private void loadPatientInfo() {
        tvTitle.setText("환자 상세 정보");
        tvPatientName.setText(patientName);
        
        // Sample patient info based on patient name
        String patientInfo = "";
        if ("김영희".equals(patientName)) {
            patientInfo = "나이: 80세\n방호실: 101호\n요양등급: 2등급\n입소일: 2023-01-15\n보호자: 김철수 (아들)\n연락처: 010-1234-5678";
        } else if ("박철수".equals(patientName)) {
            patientInfo = "나이: 85세\n방호실: 102호\n요양등급: 1등급\n입소일: 2022-08-20\n보호자: 박영희 (딸)\n연락처: 010-2345-6789";
        } else if ("이미영".equals(patientName)) {
            patientInfo = "나이: 78세\n방호실: 103호\n요양등급: 3등급\n입소일: 2023-03-10\n보호자: 이철수 (아들)\n연락처: 010-3456-7890";
        } else {
            patientInfo = "나이: -\n방호실: -\n요양등급: -\n입소일: -\n보호자: -\n연락처: -";
        }
        
        tvPatientInfo.setText(patientInfo);
    }
    
    private void setupClickListeners() {
        btnMealRecord.setOnClickListener(v -> {
            CaregiverMealRecordFragment fragment = new CaregiverMealRecordFragment();
            Bundle args = new Bundle();
            args.putString("patient_name", patientName);
            args.putString("user_role", userRole);
            fragment.setArguments(args);
            ((DashboardActivity) requireActivity()).navigateToFragment(fragment);
        });
        
        btnActivityRecord.setOnClickListener(v -> {
            CaregiverActivityRecordFragment fragment = new CaregiverActivityRecordFragment();
            Bundle args = new Bundle();
            args.putString("patient_name", patientName);
            args.putString("user_role", userRole);
            fragment.setArguments(args);
            ((DashboardActivity) requireActivity()).navigateToFragment(fragment);
        });
        
        btnNewsWrite.setOnClickListener(v -> {
            NewsWriteFragment fragment = new NewsWriteFragment();
            Bundle args = new Bundle();
            args.putString("patient_name", patientName);
            args.putString("user_role", userRole);
            // 추가 환자 정보도 전달 (Bundle에서 가져온 경우)
            Bundle currentArgs = getArguments();
            if (currentArgs != null) {
                args.putLong("patient_id", currentArgs.getLong("patient_id", 0L));
            }
            fragment.setArguments(args);
            ((DashboardActivity) requireActivity()).navigateToFragment(fragment);
        });
        
        btnIndividualNotice.setOnClickListener(v -> {
            CaregiverIndividualNoticeFragment fragment = new CaregiverIndividualNoticeFragment();
            Bundle args = new Bundle();
            args.putString("patient_name", patientName);
            args.putString("user_role", userRole);
            fragment.setArguments(args);
            ((DashboardActivity) requireActivity()).navigateToFragment(fragment);
        });
    }
}
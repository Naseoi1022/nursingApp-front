package com.example.coderelief.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.coderelief.DashboardActivity;
import com.example.coderelief.R;

public class PatientListFragment extends Fragment {
    
    private TextView tvTitle;
    private Button btnPatient1Meal, btnPatient1Activity;
    private Button btnPatient2Meal, btnPatient2Activity;
    private Button btnPatient3Meal, btnPatient3Activity;
    
    private String userRole;
    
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
        setupClickListeners();
    }
    
    private void initViews(View view) {
        tvTitle = view.findViewById(R.id.tv_title);
        btnPatient1Meal = view.findViewById(R.id.btn_patient1_meal);
        btnPatient1Activity = view.findViewById(R.id.btn_patient1_activity);
        btnPatient2Meal = view.findViewById(R.id.btn_patient2_meal);
        btnPatient2Activity = view.findViewById(R.id.btn_patient2_activity);
        btnPatient3Meal = view.findViewById(R.id.btn_patient3_meal);
        btnPatient3Activity = view.findViewById(R.id.btn_patient3_activity);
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
    
    private void setupClickListeners() {
        // Patient 1 buttons - 소식 작성, 보호자 연락
        btnPatient1Meal.setOnClickListener(v -> navigateToNewsWrite("김영희"));
        btnPatient1Activity.setOnClickListener(v -> navigateToGuardianContact("김영희"));
        
        // Patient 2 buttons - 소식 작성, 보호자 연락
        btnPatient2Meal.setOnClickListener(v -> navigateToNewsWrite("박철수"));
        btnPatient2Activity.setOnClickListener(v -> navigateToGuardianContact("박철수"));
        
        // Patient 3 buttons - 소식 작성, 보호자 연락
        btnPatient3Meal.setOnClickListener(v -> navigateToNewsWrite("이미영"));
        btnPatient3Activity.setOnClickListener(v -> navigateToGuardianContact("이미영"));
    }
    
    private void navigateToNewsWrite(String patientName) {
        // Navigate to news writing screen for the patient
        if (getContext() != null) {
            android.widget.Toast.makeText(getContext(), 
                patientName + " 환자 소식 작성 화면으로 이동", 
                android.widget.Toast.LENGTH_SHORT).show();
        }
        // TODO: Create and navigate to NewsWriteFragment
        // NewsWriteFragment fragment = new NewsWriteFragment();
        // Bundle args = new Bundle();
        // args.putString("patient_name", patientName);
        // fragment.setArguments(args);
        // ((DashboardActivity) requireActivity()).navigateToFragment(fragment);
    }
    
    private void navigateToGuardianContact(String patientName) {
        // Navigate to guardian contact screen
        ChatFragment fragment = new ChatFragment();
        Bundle args = new Bundle();
        args.putString("chat_type", "guardian");
        args.putString("patient_name", patientName);
        fragment.setArguments(args);
        ((DashboardActivity) requireActivity()).navigateToFragment(fragment);
    }
    
}
package com.example.coderelief.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.coderelief.DashboardActivity;
import com.example.coderelief.R;

public class CaregiverMainFragment extends Fragment {
    
    private Button btnRecipientList, btnNotices, btnConsultationSchedule, btnScheduleManagement;
    
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, 
                           @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_caregiver_main, container, false);
    }
    
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        
        initViews(view);
        setupClickListeners();
    }
    
    private void initViews(View view) {
        btnRecipientList = view.findViewById(R.id.btn_recipient_list);
        btnNotices = view.findViewById(R.id.btn_notices);
        btnConsultationSchedule = view.findViewById(R.id.btn_consultation_schedule);
        btnScheduleManagement = view.findViewById(R.id.btn_schedule_management);
    }
    
    private void setupClickListeners() {
        btnRecipientList.setOnClickListener(v -> {
            PatientListFragment fragment = new PatientListFragment();
            Bundle args = new Bundle();
            args.putString("user_role", "caregiver");
            fragment.setArguments(args);
            ((DashboardActivity) requireActivity()).navigateToFragment(fragment);
        });
        
        btnNotices.setOnClickListener(v -> {
            WriteNoticeFragment fragment = new WriteNoticeFragment();
            ((DashboardActivity) requireActivity()).navigateToFragment(fragment);
        });
        
        btnConsultationSchedule.setOnClickListener(v -> {
            ScheduleFragment fragment = new ScheduleFragment();
            Bundle args = new Bundle();
            args.putString("user_role", "caregiver");
            fragment.setArguments(args);
            ((DashboardActivity) requireActivity()).navigateToFragment(fragment);
        });
        
        btnScheduleManagement.setOnClickListener(v -> {
            ScheduleFragment fragment = new ScheduleFragment();
            Bundle args = new Bundle();
            args.putString("user_role", "caregiver");
            args.putBoolean("management_mode", true);
            fragment.setArguments(args);
            ((DashboardActivity) requireActivity()).navigateToFragment(fragment);
        });
    }
}